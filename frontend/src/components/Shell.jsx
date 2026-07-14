import { NavLink, Outlet, useNavigate } from "react-router-dom";
import { FiActivity, FiCalendar, FiCreditCard, FiFileText, FiHome, FiLogOut, FiMenu, FiSettings, FiShield, FiUser, FiUsers,FiCheckCircle } from "react-icons/fi";
import { useState } from "react";
import { useAuth } from "../context/AuthContext";
import background from "../assests/background.jpeg";
import logo from "../assests/logo.png";
const nav = [
  // ADMIN
  { to: "/admin", label: "Dashboard", roles: ["ADMIN"], icon: FiHome },
  { to: "/doctors", label: "Doctors", roles: ["ADMIN"], icon: FiUser },
  {
  to: "/doctor-schedules",
  label: "Doctor Schedule",
  roles: ["ADMIN"],
  icon: FiCalendar,
},
  { to: "/receptionists", label: "Receptionists", roles: ["ADMIN"], icon: FiUsers },
  { to: "/lab-technicians", label: "Lab Technicians", roles: ["ADMIN"], icon: FiFileText },
  { to: "/pharmacists", label: "Pharmacists", roles: ["ADMIN"], icon: FiActivity },
  { to: "/billing-staff", label: "Billing Staff", roles: ["ADMIN"], icon: FiCreditCard },
  { to: "/medicines", label: "Medicines", roles: ["ADMIN"], icon: FiActivity },
  { to: "/lab-tests", label: "Lab Tests", roles: ["ADMIN"], icon: FiFileText },
  { to: "/departments", label: "Departments", roles: ["ADMIN"], icon: FiHome },

  // DOCTOR
  // DOCTOR
// DOCTOR
{ to: "/doctor", label: "Dashboard", roles: ["DOCTOR"], icon: FiHome },
{ to: "/doctor/appointments", label: "My Appointments", roles: ["DOCTOR"], icon: FiCalendar },
{ to: "/doctor/patients", label: "My Patients", roles: ["DOCTOR"], icon: FiUsers },
{ to: "/doctor/medical-notes", label: "Medical Notes", roles: ["DOCTOR"], icon: FiFileText },
{ to: "/doctor/prescriptions", label: "Prescriptions", roles: ["DOCTOR"], icon: FiActivity },
{ to: "/doctor/lab-requests", label: "Lab Requests", roles: ["DOCTOR"], icon: FiActivity },
{ to: "/doctor/schedule", label: "My Schedule", roles: ["DOCTOR"], icon: FiCalendar },
{ to: "/receptionist", label: "Dashboard", roles: ["RECEPTIONIST"], icon: FiHome },
{ to: "/patients", label: "Patients", roles: ["RECEPTIONIST"], icon: FiUsers },
{ to: "/receptionist/appointments", label: "Appointments", roles: ["RECEPTIONIST"], icon: FiCalendar },
  // COMMON
  // LAB TECHNICIAN
{ to: "/lab-technician", label: "Dashboard", roles: ["LAB_TECHNICIAN"], icon: FiHome },

{ to: "/lab-technician/requests", label: "Pending Requests", roles: ["LAB_TECHNICIAN"], icon: FiFileText },

{ to: "/lab-technician/active-requests", label: "My Active Requests", roles: ["LAB_TECHNICIAN"], icon: FiActivity },

{
  to: "/lab-technician/uploaded-reports",
  label: "My Uploaded Reports",
  icon: FiCheckCircle,
  roles: ["LAB_TECHNICIAN"],
},
// PHARMACIST

{
  to: "/pharmacy/dashboard",
  label: "Dashboard",
  roles: ["PHARMACIST"],
  icon: FiHome,
},

{
  to: "/pharmacy/pending-prescriptions",
  label: "Pending Prescriptions",
  roles: ["PHARMACIST"],
  icon: FiFileText,
},

{
  to: "/pharmacy/dispensed-prescriptions",
  label: "Dispensed Prescriptions",
  roles: ["PHARMACIST"],
  icon: FiCheckCircle,
},

{
  to: "/pharmacy/my-dispensed",
  label: "My Dispensed",
  roles: ["PHARMACIST"],
  icon: FiActivity,
},
 { to: "/profile", label: "Profile", roles: [
  "ADMIN",
  "DOCTOR",
  "RECEPTIONIST",
  "LAB_TECHNICIAN",
  "PHARMACIST"
], icon: FiUser },
{ to: "/settings", label: "Settings", roles: ["ADMIN", "DOCTOR", "RECEPTIONIST","LAB_TECHNICIAN",
  "PHARMACIST"], icon: FiSettings },
  // BILLING STAFF
{
  to: "/billing/dashboard",
  label: "Dashboard",
  roles: ["BILLING_STAFF"],
  icon: FiHome,
},
{
  to: "/billing",
  label: "Generate Billing",
  roles: ["BILLING_STAFF"],
  icon: FiCreditCard,
},



{
  to: "/billing/all-bills",
  label: "All Bills",
  roles: ["BILLING_STAFF"],
  icon: FiFileText,
},

{
  to: "/billing/patient-history",
  label: "Patient History",
  roles: ["BILLING_STAFF"],
  icon: FiUsers,
},
];

export default function Shell() {
  const { user, role, logout } = useAuth();
  const [open, setOpen] = useState(false);
  const navigate = useNavigate();
  const items = nav.filter((item) => item.roles.includes(role));

  async function handleLogout() {
    await logout();
    navigate("/login", { replace: true });
  }

  return (
    <div className="min-h-screen bg-slate-50 lg:flex">
   <aside
  className={`${open ? "block" : "hidden"} fixed top-32 bottom-0 left-0 z-30 w-72 overflow-y-auto border-r border-slate-200 bg-white p-4 lg:static lg:block`}
>
      <div className="mb-8 flex justify-center rounded-xl bg-white p-3 shadow-sm">
  <img
    src={logo}
    alt="HealthNova Logo"
    className="h-24 w-auto object-contain"
  />
</div>
        <nav className="space-y-1">
          {items.map(({ to, label, icon: Icon }) => (
            <NavLink
              key={to}
              to={to}
              onClick={() => setOpen(false)}
              className={({ isActive }) => `flex items-center gap-3 rounded-lg px-3 py-2 text-sm font-semibold ${isActive ? "bg-brand-50 text-brand-700" : "text-slate-600 hover:bg-slate-50 hover:text-slate-950"}`}
            >
              <Icon className="h-5 w-5" />
              {label}
            </NavLink>
          ))}
        </nav>
      </aside>
      <div className="flex min-w-0 flex-1 flex-col">
      <header
  className="relative z-20 flex h-32 items-center justify-between border-b border-slate-200 px-6 lg:px-10"
  style={{
    backgroundImage: `url(${background})`,
    backgroundSize: "cover",
    backgroundPosition: "center",
    backgroundRepeat: "no-repeat",
  }}
>
          <button className="btn-secondary px-3 lg:hidden" onClick={() => setOpen((value) => !value)} aria-label="Toggle navigation">
            <FiMenu />
          </button>
          <div>
            <p className="text-sm font-semibold text-slate-950">{user?.name || "HealthNova User"}</p>
            <p className="text-xs text-slate-500">{role?.replace("_", " ")}</p>
          </div>
          <button className="btn-secondary" onClick={handleLogout}>
            <FiLogOut />
            Logout
          </button>
        </header>
        <main className="flex-1 p-4 lg:p-8">
          <Outlet />
        </main>
      </div>
    </div>
  );
}
