import { createContext, useContext, useEffect, useMemo, useState } from "react";
import { apiError, setUnauthorizedHandler } from "../api/client";
import { authApi } from "../api/services";
import { clearAuth, readAuth, writeAuth } from "../api/storage";
import { normalizeRole } from "../utils/roles";

const AuthContext = createContext(null);

export function AuthProvider({ children }) {
  const [auth, setAuth] = useState(() => readAuth());
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    setUnauthorizedHandler(() => setAuth(null));
  }, []);

  async function login(credentials) {
    setLoading(true);
    try {
      const data = await authApi.login(credentials);
      const nextAuth = { ...data, role: normalizeRole(data.role) };
      writeAuth(nextAuth);
      setAuth(nextAuth);
      return nextAuth;
    } catch (error) {
      throw new Error(apiError(error));
    } finally {
      setLoading(false);
    }
  }

  async function logout() {
    try {
      await authApi.logout();
    } finally {
      clearAuth();
      setAuth(null);
    }
  }

  const value = useMemo(() => ({
    auth,
    user: auth,
    role: normalizeRole(auth?.role),
    isAuthenticated: Boolean(auth?.accessToken),
    loading,
    login,
    logout
  }), [auth, loading]);

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>;
}

export function useAuth() {
  return useContext(AuthContext);
}
