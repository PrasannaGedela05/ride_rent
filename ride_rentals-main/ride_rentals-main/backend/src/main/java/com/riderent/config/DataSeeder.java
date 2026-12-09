package com.riderent.config;

import com.riderent.entity.Driver;
import com.riderent.entity.Vehicle;
import com.riderent.repository.DriverRepository;
import com.riderent.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final VehicleRepository vehicleRepository;
    private final DriverRepository driverRepository;

    @Override
    public void run(String... args) {
        if (vehicleRepository.count() == 0) {
            List<Vehicle> vehicles = buildVehicles();
            vehicleRepository.saveAll(vehicles);
            log.info("Seeded vehicles: {}", vehicles.size());
        }

        if (driverRepository.count() == 0) {
            List<Driver> drivers = buildDrivers();
            driverRepository.saveAll(drivers);
            log.info("Seeded drivers: {}", drivers.size());
        }
    }

    private Vehicle vehicle(
            String name,
            String category,
            String model,
            int year,
            int pricePerDay,
            String transmission,
            String fuelType,
            int seats,
            String description,
            String city,
            String imageUrl
    ) {
        boolean isBicycle = "bicycle".equalsIgnoreCase(category);
        return Vehicle.builder()
                .name(name)
                .category(category)
                .model(model)
                .year(year)
                .pricePerDay(pricePerDay)
                .transmission(transmission)
                .fuelType(fuelType)
                .seats(seats)
                .description(description)
                .city(city)
                .imageUrl(imageUrl)
                .features(isBicycle
                        ? List.of("Lightweight Frame", "City Ready", "Helmet Included")
                        : List.of(transmission, fuelType, seats + " Seats", "24/7 Roadside Assistance"))
                .driverAvailable(!isBicycle)
                .driverCostPerDay(isBicycle ? 0 : 1000)
                .available(true)
                .build();
    }

    private Driver driver(
            String name,
            String phone,
            int experienceYears,
            double rating,
            List<String> languages,
            String specialty,
            String licenseNumber,
            int pricePerDay,
            String city
    ) {
        return Driver.builder()
                .name(name)
                .phone(phone)
                .experienceYears(experienceYears)
                .rating(rating)
                .languages(languages)
                .specialty(specialty)
                .licenseNumber(licenseNumber)
                .pricePerDay(pricePerDay)
                .city(city)
                .available(true)
                .build();
    }

    private List<Vehicle> buildVehicles() {
        return List.of(
                // 20 cars
                vehicle("Hyundai Aura", "car", "Aura", 2020, 2200, "Manual", "Petrol", 4, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://imgd.aeplcdn.com/1056x594/n/v3kfq0b_1639123.jpg?q=80"),
                vehicle("Maruti Dzire", "car", "Dzire", 2019, 2100, "Manual", "Petrol", 4, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://www.v3cars.com/media/model-imgs/200492splendid-silver.webp"),
                vehicle("Hyundai Verna", "car", "Verna", 2021, 3200, "Automatic", "Petrol", 4, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://media.spinny.com/sp-file-system/public/2025-01-28/ac080a13ae83433daf92853feb0ffa9f/file.JPG"),
                vehicle("Honda City", "car", "City", 2018, 2800, "Manual", "Petrol", 4, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://images.hindustantimes.com/auto/img/2020/01/17/1600x900/Honda_City_1579231621108.JPG"),
                vehicle("Skoda Rapid", "car", "Rapid", 2017, 2600, "Manual", "Diesel", 4, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://auto-preprod.economictimes.indiatimes.com/files/retail_files/rapid-1504255779-prod-var.b60a09edb4ec11941e5ac40386ef1092.fill-960x548.jpg"),
                vehicle("Tata Nexon", "car", "Nexon", 2022, 3000, "Manual", "Petrol", 5, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://images.91wheels.com/assets/c_images/gallery/tata/nexon-ev/tata-nexon-ev-0-1738987688.jpg?w=840&q=50"),
                vehicle("Mahindra XUV300", "car", "XUV300", 2020, 2900, "Manual", "Diesel", 5, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://gaadiwaadi.com/wp-content/uploads/2020/07/mahindra-xuv300-mstallion-1.2L-3.jpg"),
                vehicle("Toyota Innova Crysta", "car", "Innova Crysta", 2019, 4500, "Automatic", "Diesel", 7, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://www.team-bhp.com/forum/attachments/official-new-car-reviews/2192828d1628939804-toyota-innova-crysta-official-review-img_3839.jpg"),
                vehicle("Kia Seltos", "car", "Seltos", 2021, 3500, "Automatic", "Petrol", 5, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcRFB9ycgBqSBqUDBfAaHj3q2t-gmVaHLI4fzw&s"),
                vehicle("Volkswagen Vento", "car", "Vento", 2016, 1950, "Manual", "Diesel", 4, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://imgd-ct.aeplcdn.com/664x415/n/zb8klsa_1471001.jpg?q=80"),
                vehicle("Tata Altroz", "car", "Altroz", 2021, 2000, "Manual", "Petrol", 5, "Located in Andhra Pradesh, Ongole.", "Ongole", "https://img.autocarindia.com/Galleries/20210707010126_Altroz_Dark_Exterior.jpg?w=640&q=75"),
                vehicle("Hyundai i20", "car", "i20", 2022, 2400, "Automatic", "Petrol", 5, "Located in Andhra Pradesh, Eluru.", "Eluru", "https://www.team-bhp.com/sites/default/files/styles/check_high_res/public/i20n.jpg"),
                vehicle("Maruti Baleno", "car", "Baleno", 2020, 2300, "Manual", "Petrol", 5, "Located in Andhra Pradesh, Vizianagaram.", "Vizianagaram", "https://img.autocarindia.com/ExtraImages/20220228061914_Maruti_Baleno_2022_front.jpg?w=700&c=1"),
                vehicle("Honda Amaze", "car", "Amaze", 2021, 2100, "Manual", "Diesel", 5, "Located in Andhra Pradesh, Srikakulam.", "Srikakulam", "https://imgd.aeplcdn.com/1920x1080/n/cw/ec/184377/amaze-2024-exterior-left-front-three-quarter.jpeg?isig=0&q=80&q=80"),
                vehicle("Toyota Glanza", "car", "Glanza", 2022, 2600, "Automatic", "Petrol", 5, "Located in Andhra Pradesh, Vizag.", "Visakhapatnam", "https://images.overdrive.in/wp-content/uploads/2019/06/Toyota-Glanza_launch_012.jpg"),
                vehicle("Renault Kiger", "car", "Kiger", 2021, 2700, "Manual", "Petrol", 5, "Located in Andhra Pradesh, Chittoor.", "Chittoor", "https://imgd.aeplcdn.com/1920x1080/n/cw/ec/208550/kiger-exterior-right-front-three-quarter-30.png?isig=0&q=80&q=80"),
                vehicle("Nissan Magnite", "car", "Magnite", 2022, 2800, "Automatic", "Petrol", 5, "Located in Andhra Pradesh, Hindupur.", "Hindupur", "https://www.group1nissan.co.za/blog/wp-content/uploads/refreshed-nissan-magnite-blog-image-02.jpg"),
                vehicle("Mahindra Scorpio N", "car", "Scorpio N", 2023, 5000, "Automatic", "Diesel", 7, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://stimg.cardekho.com/images/carexteriorimages/930x620/Mahindra/Scorpio-N/10818/1755775730308/front-left-side-47.jpg"),
                vehicle("Hyundai Creta", "car", "Creta", 2021, 3600, "Automatic", "Diesel", 5, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://trident-group.s3.ap-south-1.amazonaws.com/hyundai/models/colors/1705922962.png"),
                vehicle("MG Hector", "car", "Hector", 2023, 5200, "Automatic", "Petrol", 5, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://media.assettype.com/deccanherald%2Fimport%2Fsites%2Fdh%2Ffiles%2Farticleimages%2F2021%2F08%2F12%2Fdownload-1018893-1628758021.png?w=undefined&auto=format%2Ccompress&fit=max"),

                // 20 bikes
                vehicle("Yamaha MT-15", "bike", "MT-15", 2021, 1000, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://imgd.aeplcdn.com/424x424/n/cw/ec/95105/right-front-three-quarter.jpeg?q=80"),
                vehicle("Hero Xtreme 160R", "bike", "Xtreme 160R", 2020, 850, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://imgd.aeplcdn.com/1280x720/n/cw/ec/127127/xtreme-right-side-view-2.jpeg?isig=0"),
                vehicle("TVS Raider 125", "bike", "Raider", 2022, 780, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://financialexpresswpcontent.s3.amazonaws.com/uploads/2021/09/2-16.jpg"),
                vehicle("Bajaj Dominar 400", "bike", "Dominar 400", 2021, 1300, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://imgd.aeplcdn.com/1056x594/n/4mmelgb_1848766.avif?q=80"),
                vehicle("Royal Enfield Hunter 350", "bike", "Hunter 350", 2023, 1250, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://cdn.bikedekho.com/upload/standoutfeatures/65e6ec8173c8f.jpg"),
                vehicle("Suzuki Gixxer SF", "bike", "Gixxer SF", 2020, 950, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://imgd.aeplcdn.com/664x374/n/bw/models/colors/suzuki-select-model-glass-sparkle-black-1671516770018.png?q=80"),
                vehicle("KTM RC 200", "bike", "RC 200", 2022, 1150, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://cdn.bikedekho.com/upload/standoutfeatures/6606cf9a29ddf.jpg"),
                vehicle("Honda Hornet 2.0", "bike", "Hornet 2.0", 2021, 900, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://lh6.googleusercontent.com/proxy/ZqqrkPb-ODskfZBm2cm0VLbPLNK9YM_OIfy7aThzV5UGC5UnslL5aLLQiTEyFDHs9FtUkx25cm3FkSTTQqfrGwhNZ7BKPhTkF87R0w76on3a-RwqvslLHYlEW_b2nRemf-hiRw"),
                vehicle("Bajaj Pulsar N160", "bike", "Pulsar N160", 2023, 880, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://imgd.aeplcdn.com/1056x594/n/bw/models/colors/bajaj-select-model-brooklyn-black-1682766008984.jpg?q=80"),
                vehicle("Royal Enfield Himalayan", "bike", "Himalayan", 2022, 1400, "Manual", "Petrol", 2, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://www.royalenfield.com/content/dam/royal-enfield/usa/motorcycles/himalayan/colours/new-colors/studio-shots/mirage-silver/side-view.png"),
                vehicle("Honda Activa 6G", "bike", "Activa 6G", 2022, 600, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://imgd.aeplcdn.com/1280x720/n/cw/ec/44686/activa-6g-right-front-three-quarter.jpeg"),
                vehicle("TVS Jupiter Classic", "bike", "Jupiter", 2021, 580, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://www.bikes4sale.in/pictures/default/tvs-jupiter-classic/tvs-jupiter-classic-640.jpg"),
                vehicle("Suzuki Access 125", "bike", "Access 125", 2020, 620, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://imgd.aeplcdn.com/1280x720/n/cw/ec/188491/access-125-2025-right-front-three-quarter-5.jpeg?isig=0"),
                vehicle("Yamaha Fascino 125", "bike", "Fascino 125", 2023, 650, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://shantimotors.in/wp-content/uploads/2024/03/VIVID-RED-STD-1-1.webp"),
                vehicle("Hero Pleasure Plus", "bike", "Pleasure Plus", 2019, 500, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://imgd.aeplcdn.com/1056x594/n/bw/models/colors/hero-select-model-bluish-teal-1707151706460.png?q=80"),
                vehicle("TVS Ntorq 125", "bike", "Ntorq 125", 2022, 670, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://imgd.aeplcdn.com/664x374/n/cw/ec/102709/ntorq-125-left-rear-three-quarter.jpeg?isig=0&q=80"),
                vehicle("Aprilia SR 160", "bike", "SR 160", 2023, 800, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://apriliaindia.com/images/SR_160_Race.jpg"),
                vehicle("Honda Dio", "bike", "Dio", 2021, 590, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://imgd.aeplcdn.com/1280x720/n/cw/ec/201061/dio-125-right-front-three-quarter.jpeg?isig=0"),
                vehicle("Vespa SXL 150", "bike", "SXL 150", 2022, 750, "Automatic", "Petrol", 2, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://imgd.aeplcdn.com/1056x594/n/bw/models/colors/vespa-select-model-white-1683718934261.jpg?q=80"),
                vehicle("Ola S1 Air", "bike", "S1 Air", 2024, 900, "Automatic", "Electric", 2, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://images.timesdrive.in/photo/msid-151057203,thumbsize-399090/151057203.jpg"),

                // 20 trucks
                vehicle("Tata Intra V30", "truck", "Intra V30", 2021, 4600, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://smalltrucks.tatamotors.com/assets/smalltrucks/files/2025-01/2_high_power_0.jpg?VersionId=6ZDqE0LInd7hh8zK62VUjvjkZ9ej8FNp"),
                vehicle("Ashok Leyland Partner 4T", "truck", "Partner 4T", 2020, 4700, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://5.imimg.com/data5/SELLER/Default/2023/3/293817486/AM/LY/MD/95718596/4-tyre-ashok-leyland-partner-mini-truck.jpeg"),
                vehicle("Mahindra Furio 7", "truck", "Furio 7", 2022, 4900, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://www.mahindratruckandbus.com/english/images/lcv/furio7/furio7-cargo/furio-7-overview-1.jpg"),
                vehicle("Eicher Pro 2049", "truck", "Pro 2049", 2021, 4800, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://cms.eichertrucksandbuses.com/uploads/truck/img/e3fed9072b0258e30fc3c8685f5651b9.png"),
                vehicle("BharatBenz 1015R", "truck", "1015R", 2019, 5300, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://autobahntrucking.com/storage/app/vehicles/images/Bharatbenz-truck-1015R.jpg"),
                vehicle("Force Shaktiman 400", "truck", "Shaktiman 400", 2020, 4200, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://truckcdn.cardekho.com/in/force/shaktiman-400/force-shaktiman-400.jpg"),
                vehicle("Isuzu D-Max S-Cab", "truck", "D-Max S-Cab", 2021, 5000, "Manual", "Diesel", 2, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://cdn.trucksfloor.com/vehicles/truck/trf/isuzu-s-cab-z/isuzu-s-cab-z-2wd-hr-1.jpg"),
                vehicle("Piaggio Ape Xtra LDX", "truck", "Ape Xtra LDX", 2022, 3500, "Manual", "Diesel", 2, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://img.gaadibazaar.in/new-vehicle-images/1445851/conversions/63b6dd5b-c11a-4a73-ac3f-a38e89bef157-vdp.webp"),
                vehicle("Mahindra Supro Maxitruck", "truck", "Supro Maxitruck", 2019, 4000, "Manual", "Diesel", 2, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTgC_SuWadLZk0Y6c9uiqetHyPq8uS9i6QGQA&s"),
                vehicle("Tata Ultra T.7", "truck", "Ultra T.7", 2021, 5100, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://trucks.tatamotors.com/assets/trucks/files/Products/2024-02/ULTRA-T16.jpg?VersionId=V6SQyAAfw35DlXkgD9hmWXalYZ8XF0ps"),
                vehicle("Ashok Leyland Bada Dost", "truck", "Bada Dost", 2022, 4700, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://5.imimg.com/data5/XV/PH/IQ/NSDMERP-33993010/33993010-product-1566289991640.jpg"),
                vehicle("Eicher Pro 3015", "truck", "Pro 3015", 2020, 5500, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://cms.eichertrucksandbuses.com/uploads/truck/exterior/b745823d1ce0f75f4c625fdcbeca63c6.jpg"),
                vehicle("Mahindra Jayo", "truck", "Jayo", 2019, 4400, "Manual", "Diesel", 2, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://www.mahindratruckandbus.com/english/images/lcv/jayo/jayo.jpg"),
                vehicle("Tata Yodha Pickup", "truck", "Yodha Pickup", 2023, 4800, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://www.motorindiaonline.in/wp-content/uploads/2022/12/Tata-Yodha-pic-2.jpg"),
                vehicle("BharatBenz 1217C", "truck", "1217C", 2018, 5600, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://images.91trucks.com/trucks/models/46/923/bharat-benz-2823c-631159959.jpg"),
                vehicle("Tata Ace Gold Diesel+", "truck", "Ace Gold Diesel+", 2021, 3900, "Manual", "Diesel", 2, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://5.imimg.com/data5/SELLER/Default/2020/9/YF/OU/JI/73084014/tata-ace-gold-diesel-bs-vi.png"),
                vehicle("Force Traveller Delivery Van", "truck", "Traveller DV", 2020, 4600, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://5.imimg.com/data5/SELLER/Default/2024/7/432462556/MV/TX/RZ/92148596/force-traveller-delivery-van-500x500.jpg"),
                vehicle("Ashok Leyland Ecomet 1215", "truck", "Ecomet 1215", 2022, 5400, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://images.jdmagicbox.com/quickquotes/images_main/icv-distribution-ecomet-ecomet-1215-he-271956677-fw25abr2.jpg"),
                vehicle("Eicher Pro 1110XPT", "truck", "Pro 1110XPT", 2019, 5200, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://truckcdn.cardekho.com/in/eicher/pro-1110-xp/eicher-pro-1110-xp.jpg?imwidth=360&impolicy=resize"),
                vehicle("Mahindra Blazo X 28", "truck", "Blazo X 28", 2023, 5800, "Manual", "Diesel", 3, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://5.imimg.com/data5/SELLER/Default/2023/2/CP/JL/OT/140396460/mahindra-blazo-x-28-tipper.jpg"),

                // 20 buses
                vehicle("Volvo B11R", "bus", "Volvo", 2015, 10000, "Manual", "Diesel", 40, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://5.imimg.com/data5/SELLER/Default/2022/3/GN/ZT/ZQ/24161730/volvo-9400-b11r-6x2-14-5m-55-seat-coach-bus.jpg"),
                vehicle("Mercedes-Benz Multi-Axle", "bus", "Mercedes-Benz", 2018, 12000, "Manual", "Diesel", 45, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcTmrmH9fTszRkh_VK7CRCL-dUrMfy9_Gjbf95YpdlTb-mmVtm_u5uYzaT5Q5CyLLOlm594&usqp=CAU"),
                vehicle("Scania Metrolink", "bus", "Scania", 2017, 9500, "Manual", "Diesel", 35, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://i.pinimg.com/736x/24/eb/0b/24eb0b6565b25eaab85b28f8c328dbf9.jpg"),
                vehicle("Ashok Leyland Intercity", "bus", "Ashok Leyland", 2016, 11000, "Manual", "Diesel", 38, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://images.jdmagicbox.com/quickquotes/images_main/-aq7y0qf9.png"),
                vehicle("Tata Starbus Ultra", "bus", "Tata", 2019, 9800, "Manual", "Diesel", 36, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://5.imimg.com/data5/SELLER/Default/2023/12/372859027/SP/GN/TL/10286337/tata-starbus-prime-40-d-812-52-500x500.png"),
                vehicle("Eicher Skyline Pro", "bus", "Eicher", 2015, 9000, "Manual", "Diesel", 34, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://img.autocarpro.in/autocarpro/IMG/251/16251/web-eicher-skyline-pro.jpg"),
                vehicle("Volvo 9400", "bus", "Volvo", 2020, 13000, "Automatic", "Diesel", 48, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://assets.volvo.com/is/image/VolvoInformationTechnologyAB/1860x1050-volvo-9600?size=1280,720&scl=1"),
                vehicle("Force Traveller 4020", "bus", "Force", 2018, 15000, "Automatic", "Diesel", 45, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcQGORuqtLcfx9biRw_j1FgrHRGGapTR4VVvVw&s"),
                vehicle("BharatBenz Staff Bus", "bus", "BharatBenz", 2019, 14500, "Automatic", "Diesel", 50, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://www.91trucks.com/_next/image?url=https%3A%2F%2Fimages.91trucks.com%2Fbuses%2Fmodels%2F77%2F1604%2Fscania-touring-bus-hd-1251639234.jpg%3Fw%3D350%26h%3D180%3Fh%3D180%26v%3D1234&w=640&q=75"),
                vehicle("Mercedes-Benz OF 917", "bus", "Mercedes-Benz", 2017, 14000, "Automatic", "Diesel", 46, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSPOkOgyvv5sI7Kf7DSWkxgolXd_43eYJiYUQ&s"),
                vehicle("Ashok Leyland JanBus", "bus", "Ashok Leyland", 2016, 10100, "Manual", "Diesel", 40, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://buscdn.cardekho.com/in/ashok-leyland/janbus-midi/ashok-leyland-janbus-midi.jpg?imwidth=480&impolicy=resize"),
                vehicle("Volvo Hybrid Bus", "bus", "Volvo", 2018, 12100, "Manual", "Diesel", 45, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://buscdn.cardekho.com/in/volvo/hybrid-city-bus/volvo-hybrid-city-bus.jpg?imwidth=480&impolicy=resize"),
                vehicle("Isuzu LT134", "bus", "Isuzu", 2017, 9600, "Manual", "Diesel", 35, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://img.gaadibazaar.in/new-vehicle-images/1446468/conversions/ba69f2cd-f684-4fb5-b2d7-195d5b131422-vdp.webp"),
                vehicle("Tata Magna", "bus", "Tata", 2016, 11100, "Manual", "Diesel", 38, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://www.shutterstock.com/image-vector/logo-icon-sign-symbol-white-260nw-2388314325.jpg"),
                vehicle("Eicher 20.15N", "bus", "Eicher", 2020, 9900, "Manual", "Diesel", 36, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://cms.eichertrucksandbuses.com/uploads/ib/exterior/fabbea97fd7fec9cd1fa535c0717877a.jpg"),
                vehicle("SML Isuzu Executive LX", "bus", "SML Isuzu", 2019, 9100, "Manual", "Diesel", 34, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://cdn.motorfloor.com/vehicles/bus/sml-isuzu-exclusive-lx-school-bus-bs6.jpg"),
                vehicle("Scania Citywide", "bus", "Scania", 2021, 13100, "Automatic", "Diesel", 48, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://www.91trucks.com/_next/image?url=https%3A%2F%2Fimages.91trucks.com%2Fbuses%2Fmodels%2F77%2F1605%2Fscania-citywide-1954738419.jpg%3Fv%3D1234&w=640&q=75"),
                vehicle("Volvo B8R", "bus", "Volvo", 2019, 15100, "Automatic", "Diesel", 45, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://live.staticflickr.com/4888/32341297178_55f602e91d_h.jpg"),
                vehicle("BharatBenz Executive Coach", "bus", "BharatBenz", 2018, 14600, "Automatic", "Diesel", 50, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://encrypted-tbn0.gstatic.com/images?q=tbn:ANd9GcSkdkmaqGJfkufjgo7CGJx8e3gw-RwKIZEu-g&s"),
                vehicle("Ashok Leyland Mitr", "bus", "Ashok Leyland", 2016, 14100, "Automatic", "Diesel", 46, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://buscdn.cardekho.com/in/ashok-leyland/mitr/ashok-leyland-mitr.jpg?imwidth=480&impolicy=resize"),

                // 18 bicycles
                vehicle("Hero Sprint", "bicycle", "Sprint", 2021, 180, "N/A", "N/A", 1, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://assetscdn1.paytm.com/images/catalog/product/S/SC/SCOHERO-SPRINT-NEW-10834856A0BDCD2/0.jpg?imwidth=320&impolicy=hq"),
                vehicle("Btwin Riverside 120", "bicycle", "Riverside", 2020, 160, "N/A", "N/A", 1, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://contents.mediadecathlon.com/p1670555/ac8a7f35f2c32fe8ffd847e6f5f14274/p1670555.jpg?format=auto&quality=70&f=1024x0"),
                vehicle("Montra Trance Pro", "bicycle", "Trance", 2022, 200, "N/A", "N/A", 1, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://montra.in/wp-content/uploads/2021/09/trance_pro_red.png"),
                vehicle("Firefox Bad Attitude", "bicycle", "Attitude", 2021, 220, "N/A", "N/A", 1, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://images.jdmagicbox.com/quickquotes/images_main/firefox_bad_attitude_26_14_inch_bicycle_black_14031698_0.JPG"),
                vehicle("Giant Escape 3", "bicycle", "Escape", 2019, 150, "N/A", "N/A", 1, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://d2yn9m4p3q9iyv.cloudfront.net/giant/2020/escape-3/thumbs/1000/badb3.jpeg"),
                vehicle("Trek Marlin 5", "bicycle", "Marlin", 2020, 240, "N/A", "N/A", 1, "Located in Andhra Pradesh, Rajahmundry.", "Rajahmundry", "https://yellowjersey.co.in/wp-content/uploads/2023/07/Marlin5_22_34587_A_Portrait.webp"),
                vehicle("Hercules Roadeo A75", "bicycle", "Roadeo", 2022, 260, "N/A", "N/A", 1, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://hercules.in/wp-content/uploads/2022/09/Image2-2.jpg"),
                vehicle("Cannondale Trail 8", "bicycle", "Trail", 2021, 270, "N/A", "N/A", 1, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://www.sefiles.net/images/library/zoom/cannondale-women's-trail-8---2023-442656-3342087-1.png"),
                vehicle("Scott Aspect 950", "bicycle", "Aspect", 2019, 200, "N/A", "N/A", 1, "Located in Andhra Pradesh, Kurnool.", "Kurnool", "https://d1mgeijqpfaspl.cloudfront.net/uploads/bike/image_side/63e0c0e8d91cb_IMG_20230206_094021.webp"),
                vehicle("Polygon Cascade 4", "bicycle", "Cascade", 2020, 230, "N/A", "N/A", 1, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://www.cyclop.in/cdn/shop/products/CASCADE-FOUR-TA.png?v=1622134224"),
                vehicle("BSA Photon", "bicycle", "Photon", 2021, 185, "N/A", "N/A", 1, "Located in Andhra Pradesh, Vijayawada.", "Vijayawada", "https://m.media-amazon.com/images/I/61iCgZhrkiL.jpg"),
                vehicle("Lectro EHX20", "bicycle", "EHX20", 2023, 300, "Electric Assist", "Battery", 1, "Located in Andhra Pradesh, Visakhapatnam.", "Visakhapatnam", "https://choosemybicycle.com/cdn/shop/files/lectro-ehx20.jpg?v=1750228155"),
                vehicle("Ninety One Wanderer", "bicycle", "Wanderer", 2022, 210, "N/A", "N/A", 1, "Located in Andhra Pradesh, Tirupati.", "Tirupati", "https://d2f9uwgpmber13.cloudfront.net/public/image_new/43e43ac9dc1b84811753961619298.jpg"),
                vehicle("Emotorad T-Rex", "bicycle", "T-Rex", 2023, 320, "Electric", "Battery", 1, "Located in Andhra Pradesh, Guntur.", "Guntur", "https://ar-euro.s3.ap-south-1.amazonaws.com/india-webiste-17-02-24/productpage/cardandcartImages/T-Rex%2BAir_orange.jpg"),
                vehicle("Urban Terrain UT3000", "bicycle", "UT3000", 2021, 200, "N/A", "N/A", 1, "Located in Andhra Pradesh, Nellore.", "Nellore", "https://www.dealsmagnet.com/images/urban-terrain-ut3000a27-5-alloy-mtb-hardtail-cycle-o-15TP02OT.jpg"),
                vehicle("Vaux Freedom", "bicycle", "Freedom", 2021, 185, "N/A", "N/A", 1, "Located in Andhra Pradesh, Kakinada.", "Kakinada", "https://m.media-amazon.com/images/I/81FhGGavNEL._UF350,350_QL80_.jpg"),
                vehicle("Leader Scout MTB", "bicycle", "Scout", 2020, 190, "N/A", "N/A", 1, "Located in Andhra Pradesh, Anantapur.", "Anantapur", "https://m.media-amazon.com/images/I/81MFfnpOQGL._AC_UF894,1000_QL80_.jpg"),
                vehicle("Firefox Road Runner Pro", "bicycle", "Road Runner", 2023, 250, "N/A", "N/A", 1, "Located in Andhra Pradesh, Kadapa.", "Kadapa", "https://m.media-amazon.com/images/I/71B4RQcpOdL._AC_UF894,1000_QL80_.jpg")
        );
    }

    private List<Driver> buildDrivers() {
        return List.of(
                driver("Ramesh Kumar", "+91-9012345678", 12, 4.8, List.of("Telugu", "English"), "Intercity Andhra Pradesh", "DL-AP-1001", 1200, "Vijayawada"),
                driver("Suresh Babu", "+91-9023456789", 8, 4.6, List.of("Telugu"), "City & Highway", "DL-AP-1002", 1000, "Visakhapatnam"),
                driver("Anil Reddy", "+91-9034567890", 15, 4.9, List.of("Telugu", "English"), "Long Distance", "DL-AP-1003", 1500, "Tirupati"),
                driver("Kiran Kumar", "+91-9045678901", 7, 4.5, List.of("Telugu"), "Airport Transfers", "DL-AP-1004", 1100, "Guntur"),
                driver("Sasidhar", "+91-9056789012", 10, 4.7, List.of("Telugu", "Hindi"), "Family Tours", "DL-AP-1005", 1250, "Nellore"),
                driver("Pradeep", "+91-9067890123", 9, 4.6, List.of("Telugu"), "Business Travel", "DL-AP-1006", 1150, "Rajahmundry"),
                driver("Venkatesh", "+91-9078901234", 20, 4.9, List.of("Telugu", "English"), "Senior Driver", "DL-AP-1007", 1600, "Kakinada"),
                driver("Manoj", "+91-9089012345", 6, 4.4, List.of("Telugu"), "Short Trips", "DL-AP-1008", 950, "Anantapur"),
                driver("Hari", "+91-9090123456", 11, 4.7, List.of("Telugu", "English"), "Tour Guide Driver", "DL-AP-1009", 1300, "Kurnool"),
                driver("Ajay", "+91-9101234567", 5, 4.3, List.of("Telugu"), "City", "DL-AP-1010", 900, "Kadapa"),
                driver("Raju", "+91-9112345678", 13, 4.8, List.of("Telugu", "Hindi"), "Intercity", "DL-AP-1011", 1350, "Vijayawada"),
                driver("Vijay", "+91-9123456789", 14, 4.9, List.of("Telugu", "English"), "Long Hauls", "DL-AP-1012", 1550, "Visakhapatnam"),
                driver("Siddharth", "+91-9134567890", 4, 4.2, List.of("Telugu"), "Short Trips", "DL-AP-1013", 850, "Tirupati"),
                driver("Lokesh", "+91-9145678901", 16, 4.9, List.of("Telugu"), "Touring Andhra Pradesh", "DL-AP-1014", 1700, "Guntur"),
                driver("Kalyan", "+91-9156789012", 8, 4.5, List.of("Telugu"), "Event Driver", "DL-AP-1015", 1050, "Nellore"),
                driver("Naveen", "+91-9167890123", 9, 4.6, List.of("Telugu", "English"), "Airport & City", "DL-AP-1016", 1200, "Rajahmundry"),
                driver("Anwar", "+91-9178901234", 7, 4.4, List.of("Telugu", "Hindi"), "Driver for Bikes", "DL-AP-1017", 950, "Kakinada"),
                driver("Rangan", "+91-9189012345", 10, 4.7, List.of("Telugu"), "Long Distance", "DL-AP-1018", 1300, "Anantapur"),
                driver("Bhanu", "+91-9190123456", 12, 4.8, List.of("Telugu"), "Family Tours", "DL-AP-1019", 1400, "Kurnool"),
                driver("Chandra", "+91-9201234567", 11, 4.7, List.of("Telugu", "English"), "Senior Driver", "DL-AP-1020", 1500, "Kadapa"),
                driver("Deepak", "+91-9212345678", 6, 4.5, List.of("Telugu"), "Local Trips", "DL-AP-1021", 980, "Vijayawada"),
                driver("Eeshan", "+91-9223456789", 3, 4.1, List.of("Telugu"), "Short Trips", "DL-AP-1022", 800, "Visakhapatnam"),
                driver("Farhan", "+91-9234567890", 9, 4.6, List.of("Telugu", "English"), "Weekend Trips", "DL-AP-1023", 1250, "Tirupati"),
                driver("Gopal", "+91-9245678901", 18, 4.9, List.of("Telugu"), "Very Experienced", "DL-AP-1024", 1750, "Guntur"),
                driver("Hemanth", "+91-9256789012", 7, 4.4, List.of("Telugu"), "Event Driver", "DL-AP-1025", 1000, "Nellore"),
                driver("Irfan", "+91-9267890123", 10, 4.7, List.of("Telugu", "English"), "Intercity", "DL-AP-1026", 1300, "Rajahmundry")
        );
    }
}
