import { api } from "./client";

const unwrap = (promise) => promise.then((response) => response.data);

export const authApi = {
  adminExists: () => unwrap(api.get("/api/auth/admin-exists")),
  createFirstAdmin: (payload) => unwrap(api.post("/api/auth/create-first-admin", payload)),
  login: (payload) => unwrap(api.post("/api/auth/login", payload)),
  forgotPassword: (payload) => unwrap(api.post("/api/auth/forgot-password", payload)),
  verifyOtp: (payload) => unwrap(api.post("/api/auth/verify-otp", payload)),
  resetPassword: (payload) => unwrap(api.post("/api/auth/reset-password", payload)),
  changePassword: (payload) => unwrap(api.put("/api/auth/change-password", payload)),
  logout: () => unwrap(api.post("/api/auth/logout"))
};

export const endpoints = {
  adminDashboard: { label: "Admin Dashboard", list: "/api/admin/dashboard" },
doctorDashboard: {
  label: "Doctor Dashboard",
  list: (doctorName) =>
    `/api/doctors/dashboard/${encodeURIComponent(doctorName)}`
},
  receptionistDashboard: { label: "Receptionist Dashboard", list: "/api/receptionist/dashboard" },
  labTechnicianDashboard: { label: "Lab Technician Dashboard", list: "/api/lab-technician/dashboard" },
  billingDashboard: { label: "Billing Dashboard", list: "/api/billing/dashboard" },
  pharmacyDashboard: { label: "Pharmacy Dashboard", list: "/api/prescriptions/dashboard" },
patients: {
  label: "Patients",

  list: (doctorName) => {
    if (doctorName) {
      return `/api/doctors/patients/${encodeURIComponent(doctorName)}`;
    }
    return "/api/patients";
  },

  create: "/api/patients",

  update: (id) => `/api/patients/${id}`,

  remove: (id) => `/api/patients/${id}`,

  searchById: (id) => `/api/patients/search/id/${id}`,

  searchByName: (name) =>
    `/api/patients/search/name/${encodeURIComponent(name)}`
},
appointments: {
  label: "Appointments",
  list: (doctorName) =>
    doctorName
      ? `/api/doctors/appointments/${encodeURIComponent(doctorName)}`
      : "/api/appointments",
  create: "/api/appointments/book",
  cancel: (id) => `/api/appointments/cancel/${id}`,
  complete: (id) => `/api/appointments/complete/${id}`
},
  doctors: { label: "Doctors", list: "/api/admin/doctors", create: "/api/admin/doctors", update: (id) => `/api/admin/doctors/${id}`, status: (id) => `/api/admin/doctors/${id}/status` },
  receptionists: { label: "Receptionists", list: "/api/admin/receptionists", create: "/api/admin/receptionists", update: (id) => `/api/admin/receptionists/${id}`, status: (id) => `/api/admin/receptionists/${id}/status` },
  labTechnicians: { label: "Lab Technicians", list: "/api/admin/lab-technicians", create: "/api/admin/lab-technicians", update: (id) => `/api/admin/lab-technicians/${id}`, status: (id) => `/api/admin/lab-technicians/${id}/status` },
  pharmacists: { label: "Pharmacists", list: "/api/admin/pharmacists", create: "/api/admin/pharmacists", update: (id) => `/api/admin/pharmacists/${id}`, status: (id) => `/api/admin/pharmacists/${id}/status` },
  billingStaff: { label: "Billing Staff", list: "/api/admin/billing-staff", create: "/api/admin/billing-staff", update: (id) => `/api/admin/billing-staff/${id}`, status: (id) => `/api/admin/billing-staff/${id}/status` },
 medicines: {
  label: "Medicines",
  list: "/api/medicines",
  create: "/api/admin/medicines",
  update: (id) => `/api/medicines/${id}`,
  status: (id) => `/api/medicines/${id}/status`,
  lowStock: "/api/medicines/low-stock"
},
  labTestMasters: { label: "Lab Test Catalog", list: "/api/admin/lab-tests", create: "/api/admin/lab-tests", update: (id) => `/api/admin/lab-tests/${id}`, status: (id) => `/api/admin/lab-tests/${id}/status` },
  departments: { label: "Departments", list: "/api/admin/departments", create: "/api/admin/departments", update: (id) => `/api/admin/departments/${id}`, status: (id) => `/api/admin/departments/${id}/status` },
  labTests: { label: "Lab Tests", list: "/api/lab-tests", create: "/api/lab-tests", update: (id) => `/api/lab-tests/${id}`, remove: (id) => `/api/lab-tests/${id}` },
  labRequests: { label: "Lab Requests", list: "/api/lab-requests", create: "/api/lab-requests", accept: (id) => `/api/lab-requests/${id}/accept`, pending: "/api/lab-requests/pending" },
  labReports: { label: "Lab Reports", list: "/api/lab-reports", create: "/api/lab-reports", mine: "/api/lab-reports/my-reports" },
  medicalNotes: { label: "Medical Notes", list: "/api/medical-notes", create: "/api/medical-notes" },
 prescriptions: {
  label: "Prescriptions",
  list: "/api/prescriptions",
  create: "/api/prescriptions",
  addMedicine: "/api/prescriptions/add-medicine",
  pending: "/api/prescriptions/pending",
  dispense: (id) => `/api/prescriptions/dispense/${id}`
},

doctorSchedules: {
  label: "Doctor Schedule",
  list: "/api/doctor-schedules",
  create: "/api/doctor-schedules"
},

billing: {
  label: "Billing",
  list: "/api/billing",
  create: "/api/billing"
},

};

export const resourceApi = {
 list: (key, param) => {
  const endpoint = endpoints[key].list;

  return unwrap(
    api.get(
      typeof endpoint === "function"
        ? endpoint(param)
        : endpoint
    )
  );
},
  

  get: (path) => unwrap(api.get(path)),

  create: (key, payload) =>
    unwrap(api.post(endpoints[key].create, payload)),

  update: (key, id, payload) =>
    unwrap(api.put(endpoints[key].update(id), payload)),

  remove: (key, id) =>
    unwrap(api.delete(endpoints[key].remove(id))),

  post: (path, payload) =>
    unwrap(api.post(path, payload)),

  put: (path, payload) =>
    unwrap(api.put(path, payload))
};