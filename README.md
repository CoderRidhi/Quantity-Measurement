# Quantity Measurement — Microservices

Original monolith split into 3 independently runnable pieces. **No backend business
logic was changed** — classes were only moved/regrouped so each service owns just
its own responsibility.

```
quantity-measurement-microservices/
├── auth-service/        Spring Boot app → runs on port 8080
├── quantity-service/    Spring Boot app → runs on port 8081
└── frontend/            React + Vite app → runs on port 5173
```

## What went where

**auth-service (8080)** — everything related to logging in:
- `AuthController` → `GET /api/auth/login` (redirects to Google)
- `CustomOAuth2UserService`, `OAuth2LoginSuccessHandler`
- `JwtUtil` (signs the JWT after Google login succeeds)
- `SecurityConfig` (OAuth2 login flow)

**quantity-service (8081)** — everything related to the quantity calculations
(unchanged code, unchanged endpoints, unchanged DB):
- `QuantityMeasurementController` (`/api/quantity/**`)
- Service, repository, entity, DTOs, exception handling
- `Quantity` / unit classes (Length, Weight, Volume, Temperature)
- `JwtUtil` + `JwtAuthenticationFilter` (only *verifies* the JWT that
  auth-service issued — it does not do the Google login itself)
- H2 in-memory DB (same schema, same `application.properties` values)

Both services share the exact same `jwt.secret` value, since auth-service signs
tokens and quantity-service verifies them independently (no shared code/library
needed — that's normal for this kind of split).

**frontend (5173)** — 100% the same React app, same components, same pages,
same API call code. The **only** change is in `vite.config.js`: the dev proxy now
sends `/api/auth`, `/oauth2`, `/login` to `localhost:8080` and `/api/quantity` to
`localhost:8081`, instead of everything going to one backend.

## How to run

Open 3 terminals.

**1) auth-service**
```bash
cd auth-service
# Google OAuth2 credentials already in src/main/resources/application-local.properties
mvn spring-boot:run
```
Runs on `http://localhost:8080`.

**2) quantity-service**
```bash
cd quantity-service
mvn spring-boot:run
```
Runs on `http://localhost:8081`. H2 console at `http://localhost:8081/h2-console`,
Swagger UI at `http://localhost:8081/swagger-ui.html`.

**3) frontend**
```bash
cd frontend
npm install
npm run dev
```
Runs on `http://localhost:5173`.

## Login flow (unchanged, just split across two ports now)

1. Browser hits `http://localhost:5173` → frontend calls `/api/auth/login`
   → proxied to auth-service (8080) → 302 redirect to Google.
2. Google redirects back to auth-service → `OAuth2LoginSuccessHandler` issues a
   JWT → browser is redirected to `http://localhost:5173/oauth-success?token=...`.
3. Frontend stores the JWT in `localStorage` and attaches it as
   `Authorization: Bearer <token>` on every call to `/api/quantity/**`
   (proxied to quantity-service, port 8081), which verifies the token with the
   same `jwt.secret`.

## Note on secrets

`auth-service/src/main/resources/application-local.properties` contains the same
Google OAuth2 client id/secret that were already in the original project. Treat
them as dev-only credentials — don't commit them to a public repo, and rotate
them in Google Cloud Console if this project is ever made public.
