export const roles = {
  ADMIN: "ADMIN",
  SUPER_ADMIN: "ADMIN",
  DOCTOR: "DOCTOR",
  RECEPTIONIST: "RECEPTIONIST",
  LAB_TECHNICIAN: "LAB_TECHNICIAN",
  PHARMACIST: "PHARMACIST",
  BILLING_STAFF: "BILLING_STAFF"
};

export function normalizeRole(role) {
  return roles[String(role || "").replace("ROLE_", "")] || role || "";
}

export function dashboardPath(role) {
  const normalized = normalizeRole(role);
  return {
    ADMIN: "/admin",
    DOCTOR: "/doctor",
    RECEPTIONIST: "/receptionist",
    LAB_TECHNICIAN: "/lab-technician",
    PHARMACIST: "/pharmacy",
    BILLING_STAFF: "/billing"
  }[normalized] || "/profile";
}
