import React, { createContext, useContext, useState, useEffect } from "react";
import type { User } from "@shared/schema";

export type AuthUser = Omit<User, "password"> & {
  _id: string;
  password?: string;
  role?: string;
};

interface AuthContextType {
  user: AuthUser | null;
  token: string | null;
  login: (token: string, user: AuthUser) => void;
  logout: () => void;
  isAuthenticated: boolean;
}

const AuthContext = createContext<AuthContextType | undefined>(undefined);

export function AuthProvider({ children }: { children: React.ReactNode }) {
  const [user, setUser] = useState<AuthUser | null>(null);
  const [token, setToken] = useState<string | null>(null);
  useEffect(() => {
    try {
      const storedToken = localStorage.getItem("token");
      const storedUser = localStorage.getItem("user");
      if (storedToken && storedUser) {
        setToken(storedToken);
        setUser(JSON.parse(storedUser));

        fetch("/api/auth/me", {
          headers: { Authorization: `Bearer ${storedToken}` },
        })
          .then(async (res) => {
            if (res.status === 401 || res.status === 403) {
              setToken(null);
              setUser(null);
              localStorage.removeItem("token");
              localStorage.removeItem("user");
              return;
            }
            if (res.ok) {
              const freshUser = await res.json();
              const normalized = { ...freshUser, _id: freshUser._id || freshUser.id };
              setUser(normalized);
              localStorage.setItem("user", JSON.stringify(normalized));
            }
          })
          .catch(() => {
            // Keep cached auth state if backend is momentarily unreachable
          });
      }
    } catch (err) {
      console.error("Error loading auth data:", err);
      localStorage.removeItem("token");
      localStorage.removeItem("user");
    }
  }, []);

  const login = (newToken: string, newUser: AuthUser) => {
    const normalizedUser: AuthUser = {
      ...newUser,
      _id: newUser._id || newUser.id,
    };
    setToken(newToken);
    setUser(normalizedUser);
    localStorage.setItem("token", newToken);
    localStorage.setItem("user", JSON.stringify(normalizedUser));
  };

  const logout = () => {
    setToken(null);
    setUser(null);
    localStorage.removeItem("token");
    localStorage.removeItem("user");
  };

  return (
    <AuthContext.Provider
      value={{ user, token, login, logout, isAuthenticated: !!(token && user) }}
    >
      {children}
    </AuthContext.Provider>
  );
}

export function useAuth() {
  const context = useContext(AuthContext);
  if (!context) throw new Error("useAuth must be used within an AuthProvider");
  return context;
}
