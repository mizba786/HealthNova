import axios from "axios";
import { clearAuth, readAuth, writeAuth } from "./storage";

export const api = axios.create({
  baseURL: import.meta.env.VITE_API_BASE_URL || "",
  headers: {
    "Content-Type": "application/json"
  }
});

let onUnauthorized = null;

export function setUnauthorizedHandler(handler) {
  onUnauthorized = handler;
}

api.interceptors.request.use((config) => {
  const auth = readAuth();
  if (auth?.accessToken) {
    config.headers.Authorization = `Bearer ${auth.accessToken}`;
  }
  return config;
});

api.interceptors.response.use(
  (response) => response,
  async (error) => {
    const original = error.config;
    const auth = readAuth();

    if (error.response?.status === 401 && auth?.refreshToken && !original?._retry) {
      original._retry = true;
      try {
        const { data } = await axios.post(`${api.defaults.baseURL}/api/auth/refresh-token`, {
          refreshToken: auth.refreshToken
        });
        const nextAuth = { ...auth, ...data };
        writeAuth(nextAuth);
        original.headers.Authorization = `Bearer ${nextAuth.accessToken}`;
        return api(original);
      } catch {
        clearAuth();
        onUnauthorized?.();
      }
    }

    return Promise.reject(error);
  }
);

export function apiError(error) {
  const data = error?.response?.data;
  if (typeof data === "string") return data;
  if (data?.message) return data.message;
  if (data?.error) return data.error;
  return error?.message || "Something went wrong";
}
