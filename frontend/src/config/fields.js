export const fieldSets = {
  patients: ["name", "age", "gender", "phoneNumber", "address", "bloodGroup", "emergencyContact"],
  appointments: ["patientId", "doctorId", "appointmentDate", "appointmentTime", "reason"],
doctors: [
  "name",
  "email",
  "phoneNumber",
  "password",
  "gender",
  "department",
  "qualification",
  "experience",
  "consultationFee",
  "availability",
  "address"
],
  receptionists: ["name", "email", "phoneNumber", "password"],
 labTechnicians: [
  "name",
  "email",
  "phoneNumber",
  "password",
  "gender",
  "qualification",
  "department",
  "experience",
  "labTestId",
  "shift",
  "address"
],
  pharmacists: ["name", "email", "phoneNumber", "password", "gender", "qualification", "experience", "licenseNumber", "shift", "address"],
  billingStaff: ["name", "email", "phoneNumber", "password", "gender", "qualification", "experience", "shift", "address"],
  medicines: ["medicineName", "category", "manufacturer", "price", "stockQuantity"],
  labTestMasters: ["testName", "category", "price"],
  departments: ["departmentName"],
  labTests: ["patientId", "patientName", "doctorName", "testName", "result", "status", "testDate"],
  labRequests: ["appointmentId", "labTestId", "priority"],
  labReports: ["requestId", "testResult", "remarks"],
  medicalNotes: ["appointmentId", "chiefComplaint", "vitals", "examination", "assessment", "plan"],
  prescriptions: ["appointmentId"],
  billing: ["appointmentId", "paymentMethod"]
};

export const tableColumns = {
  patients: ["patientId", "name", "age", "gender", "phoneNumber", "bloodGroup"],
  appointments: ["appointmentId", "patientName", "doctorName", "appointmentDate", "appointmentTime", "status"],
doctors: [
  "doctorId",
  "name",
  "department",
  "qualification",
  "experience",
  "consultationFee",
  "availability",
  "active"
],
  receptionists: ["id", "name", "email", "phoneNumber", "active"],
  labTechnicians: ["technicianId", "name", "department", "shift", "active"],
  pharmacists: ["pharmacistId", "name", "licenseNumber", "shift", "active"],
  billingStaff: ["staffId", "name", "shift", "active"],
  medicines: ["medicineId", "medicineName", "category", "price", "stockQuantity", "status"],
  labTestMasters: ["labTestId", "testName", "category", "price", "status"],
  departments: ["departmentId", "departmentName", "status"],
  labTests: ["labTestId", "patientName", "doctorName", "testName", "status", "testDate"],
  labRequests: ["requestId", "patientName", "doctorName", "testName", "priority", "status"],
  labReports: ["reportId", "patientName", "doctorName", "testName", "uploadedBy", "uploadedAt"],
  medicalNotes: ["noteId", "patientName", "doctorName", "chiefComplaint", "createdAt"],
  prescriptions: ["prescriptionId", "patientName", "doctorName", "status", "dispensedBy"],
  billing: ["billId", "patientName", "totalAmount", "paymentMethod", "paymentStatus", "generatedAt"]
};

export function labelFor(value) {
  return value
    .replace(/([A-Z])/g, " $1")
    .replace(/^./, (letter) => letter.toUpperCase());
}

export function inputType(field) {
  if (field.toLowerCase().includes("password")) return "password";
  if (field.toLowerCase().includes("email")) return "email";
  if (field.toLowerCase().includes("date")) return "date";
  if (field.toLowerCase().includes("time")) return "time";
  if (["age", "experience", "price", "stockQuantity", "consultationFee", "extraCharges", "discount"].includes(field)) return "number";
  return "text";
}
