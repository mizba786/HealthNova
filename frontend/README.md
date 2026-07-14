# HealthNova Frontend

React + Vite frontend for the HealthNova Spring Boot backend.

## Run

```bash
npm install
npm run dev
```

The Vite dev server proxies `/api` requests to `http://localhost:8080`. For a different backend URL, copy `.env.example` to `.env` and set `VITE_API_BASE_URL`.

## Backend Integration

This frontend uses the existing Spring Boot REST API only. Auth uses `/api/auth/login`, password recovery uses the OTP/reset endpoints, protected routes use the JWT response role, and Axios attaches `Authorization: Bearer <token>` to API calls.
