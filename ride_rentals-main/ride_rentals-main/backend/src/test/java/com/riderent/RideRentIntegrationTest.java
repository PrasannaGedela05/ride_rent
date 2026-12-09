package com.riderent;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.riderent.repository.ContactMessageRepository;
import com.riderent.repository.VehicleRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class RideRentIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private VehicleRepository vehicleRepository;

    @Autowired
    private ContactMessageRepository contactMessageRepository;

    @Test
    void seededFleetIsAvailablePublicly() throws Exception {
        assertThat(vehicleRepository.count()).isEqualTo(98);

        mockMvc.perform(get("/api/vehicles").param("category", "car"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20))
                .andExpect(jsonPath("$[0]._id").isNotEmpty())
                .andExpect(jsonPath("$[0].id").isNotEmpty());

        mockMvc.perform(get("/api/vehicles/category/bikes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(20));
    }

    @Test
    void authBookingAndContactEndToEnd() throws Exception {
        // 1. Register a user
        String registerPayload = objectMapper.writeValueAsString(Map.of(
                "username", "testrider",
                "email", "testrider@example.com",
                "password", "Secret@123",
                "fullName", "Test Rider",
                "phone", "9876543210"
        ));

        MvcResult regResult = mockMvc.perform(post("/api/auth/signup")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(registerPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.token").isNotEmpty())
                .andExpect(jsonPath("$.user._id").isNotEmpty())
                .andReturn();

        JsonNode regJson = objectMapper.readTree(regResult.getResponse().getContentAsString());
        String token = regJson.get("token").asText();
        String userId = regJson.get("user").get("_id").asText();

        // 2. Verify /api/auth/me
        mockMvc.perform(get("/api/auth/me")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.username").value("testrider"));

        // 3. Login via /api/auth/login
        String loginPayload = objectMapper.writeValueAsString(Map.of(
                "username", "testrider",
                "password", "Secret@123"
        ));
        mockMvc.perform(post("/api/auth/login")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(loginPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.token").isNotEmpty());

        // 4. Pick a car and driver in Vijayawada
        MvcResult carRes = mockMvc.perform(get("/api/vehicles").param("category", "car"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode firstCar = objectMapper.readTree(carRes.getResponse().getContentAsString()).get(0);
        String vehicleId = firstCar.get("_id").asText();
        int carPrice = firstCar.get("pricePerDay").asInt();

        mockMvc.perform(get("/api/vehicle/" + vehicleId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$._id").value(vehicleId));

        MvcResult driverRes = mockMvc.perform(get("/api/drivers").param("city", "Vijayawada"))
                .andExpect(status().isOk())
                .andReturn();
        JsonNode firstDriver = objectMapper.readTree(driverRes.getResponse().getContentAsString()).get(0);
        String driverId = firstDriver.get("_id").asText();
        int driverPrice = firstDriver.get("pricePerDay").asInt();

        // 5. Unauthenticated booking is rejected with 401
        String bookingPayload = objectMapper.writeValueAsString(Map.of(
                "userId", userId,
                "vehicleId", vehicleId,
                "driverId", driverId,
                "startDate", "2026-12-10T00:00:00.000Z",
                "endDate", "2026-12-12T00:00:00.000Z"
        ));

        mockMvc.perform(post("/api/bookings")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bookingPayload))
                .andExpect(status().isUnauthorized());

        // 6. Authenticated booking succeeds for 2 days
        MvcResult bookRes = mockMvc.perform(post("/api/bookings")
                        .header("Authorization", "Bearer " + token)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(bookingPayload))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.ok").value(true))
                .andExpect(jsonPath("$.booking.totalAmount").value((carPrice + driverPrice) * 2))
                .andReturn();

        String bookingId = objectMapper.readTree(bookRes.getResponse().getContentAsString())
                .get("bookingId").asText();

        // 7. Fetch bookings via both /api/bookings/{userId} and /api/bookings/my
        mockMvc.perform(get("/api/bookings/" + userId)
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].vehicleId.name").value(firstCar.get("name").asText()))
                .andExpect(jsonPath("$[0].driverId.name").value(firstDriver.get("name").asText()));

        mockMvc.perform(get("/api/bookings/my")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));

        // 8. Cancel booking
        mockMvc.perform(patch("/api/bookings/" + bookingId + "/cancel")
                        .header("Authorization", "Bearer " + token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("cancelled"));

        // 9. Contact form
        long beforeContacts = contactMessageRepository.count();
        String contactPayload = objectMapper.writeValueAsString(Map.of(
                "name", "Test User",
                "email", "user@example.com",
                "subject", "Rental Question",
                "message", "Do you offer weekly discounts?"
        ));
        mockMvc.perform(post("/api/contact")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(contactPayload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        assertThat(contactMessageRepository.count()).isEqualTo(beforeContacts + 1);
    }
}
