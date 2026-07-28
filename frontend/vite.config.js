import { defineConfig } from "vite";
import react from "@vitejs/plugin-react";

// Microservices split:
// - auth-service   -> http://localhost:8080 (Google OAuth2 login + JWT issuing)
// - quantity-service -> http://localhost:8081 (quantity APIs, protected by JWT)
// The frontend code itself is unchanged - only these proxy targets are split
// so relative calls like "/api/auth/login" and "/api/quantity/..." keep working.
export default defineConfig({
  plugins: [react()],
  server: {
    port: 5173,
    proxy: {
      "/api/auth": {
        target: "http://localhost:8082",
        changeOrigin: true,
      },
      "/oauth2": {
        target: "http://localhost:8082",
        changeOrigin: true,
      },
      "/login": {
        target: "http://localhost:8082",
        changeOrigin: true,
      },
      "/api/quantity": {
        target: "http://localhost:8081",
        changeOrigin: true,
      },
    },
  },
});
