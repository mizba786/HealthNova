import { Navigate, Outlet, useLocation } from "react-router-dom";
import { useAuth } from "../context/AuthContext";
import { dashboardPath } from "../utils/roles";

export default function ProtectedRoute({ roles }) {
  const { isAuthenticated, role, auth } = useAuth();
  const location = useLocation();

  console.log("========== ProtectedRoute ==========");
  console.log("PATH :", location.pathname);
  console.log("AUTH :", auth);
  console.log("ROLE :", role);
  console.log("isAuthenticated :", isAuthenticated);
  console.log("Allowed Roles :", roles);

  if (!isAuthenticated) {
    console.log("Redirecting to LOGIN");
    return <Navigate to="/login" replace state={{ from: location }} />;
  }

  if (roles?.length && !roles.includes(role)) {
    console.log("Redirecting to Dashboard");
    return <Navigate to={dashboardPath(role)} replace />;
  }

  return <Outlet />;
}