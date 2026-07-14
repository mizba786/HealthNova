import { Navigate, Route, Routes } from "react-router-dom";
import ProtectedRoute from "./components/ProtectedRoute";
import Shell from "./components/Shell";
import Dashboard from "./pages/Dashboard";
import ResourcePage from "./pages/ResourcePage";
import ForgotPassword from "./pages/auth/ForgotPassword";
import CreateFirstAdmin from "./pages/CreateFirstAdmin";
import Login from "./pages/auth/Login";
import OtpVerification from "./pages/auth/OtpVerification";
import ResetPassword from "./pages/auth/ResetPassword";
import Profile from "./pages/Profile";
import Settings from "./pages/Settings";
import DoctorAppointments from "./pages/DoctorAppointments";
import DoctorPatients from "./pages/DoctorPatients";
import DoctorMedicalNotes from "./pages/DoctorMedicalNotes";
import DoctorPrescriptions from "./pages/DoctorPrescriptions";
import DoctorLabRequests from "./pages/DoctorLabRequests";
import LabTechnicianRequests from "./pages/LabTechnicianRequests";
import DoctorScheduleManagement from "./pages/DoctorScheduleManagement";
import LabTechnicianActiveRequests from "./pages/LabTechnicianActiveRequests";
import LabTechnicianUploadReport from "./pages/LabTechnicianUploadReport";
import LabTechnicianUploadedReports from "./pages/LabTechnicianUploadedReports";
import DoctorSchedule from "./pages/DoctorSchedule";
import DoctorPatientProfile from "./pages/DoctorPatientProfile";
import ReceptionistAppointments from "./pages/ReceptionistAppointments";
import PharmacyDashboard from "./pages/PharmacyDashboard";
import PharmacyPendingPrescriptions from "./pages/PharmacyPendingPrescriptions";
import PharmacyPrescriptionDetails from "./pages/PharmacyPrescriptionDetails";
import PharmacyDispensedPrescriptions from "./pages/PharmacyDispensedPrescriptions";
import PharmacyMyDispensed from "./pages/PharmacyMyDispensed";
import AllBills from "./pages/AllBills";
import PatientHistory from "./pages/PatientHistory";

export default function App() {
return (
<Routes>
  <Route
  path="/create-first-admin"
  element={<CreateFirstAdmin />}
/>
<Route path="/login" element={<Login />} />
<Route path="/forgot-password" element={<ForgotPassword />} />
<Route path="/otp-verification" element={<OtpVerification />} />
<Route path="/reset-password" element={<ResetPassword />} />

<Route element={<ProtectedRoute />}>  
    <Route element={<Shell />}>  

      <Route index element={<Navigate to="/admin" replace />} />  

      {/* ================= ADMIN ================= */}  
      {/* ================= ADMIN ================= */}

<Route element={<ProtectedRoute roles={["ADMIN"]} />}>

<Route
path="/admin"
element={
<Dashboard  
title="Admin Dashboard"  
subtitle="Manage all hospital resources from one place."  
endpointKey="adminDashboard"  
/>
}
/>

<Route
path="/doctors"
element={
<ResourcePage  
resourceKey="doctors"  
title="Doctors"  
description="Create and manage doctors."  
/>
}
/>
<Route
  path="/doctor-schedules"
  element={<DoctorScheduleManagement />}
/>

<Route
path="/receptionists"
element={
<ResourcePage  
resourceKey="receptionists"  
title="Receptionists"  
description="Create and manage receptionists."  
/>
}
/>

{/* ✅ ADD THIS BACK */}
<Route
path="/lab-technicians"
element={
<ResourcePage  
resourceKey="labTechnicians"  
title="Lab Technicians"  
description="Create and manage lab technicians."  
/>
}
/>

<Route
path="/pharmacists"
element={
<ResourcePage  
resourceKey="pharmacists"  
title="Pharmacists"  
description="Create and manage pharmacists."  
/>
}
/>

<Route
path="/billing-staff"
element={
<ResourcePage  
resourceKey="billingStaff"  
title="Billing Staff"  
description="Create and manage billing staff."  
/>
}
/>

<Route
path="/medicines"
element={
<ResourcePage  
resourceKey="medicines"  
title="Medicines"  
description="Manage medicine master."  
/>
}
/>

<Route
path="/lab-tests"
element={
<ResourcePage  
resourceKey="labTestMasters"  
title="Lab Test Master"  
description="Manage laboratory tests."  
/>
}
/>

<Route
path="/departments"
element={
<ResourcePage  
resourceKey="departments"  
title="Departments"  
description="Manage hospital departments."  
/>
}
/>

</Route>  
          {/* ================= DOCTOR ================= */}  <Route element={<ProtectedRoute roles={["DOCTOR"]} />}>

<Route
path="/doctor"
element={
<Dashboard  
title="Doctor Dashboard"  
subtitle="Appointments and clinical activity."  
endpointKey="doctorDashboard"  
/>
}
/>

<Route
path="/doctor/appointments"
element={<DoctorAppointments />}
/>
<Route
path="/doctor/patients"
element={<DoctorPatients />}
/>
<Route
path="/doctor/medical-notes"
element={<DoctorMedicalNotes />}
/>
<Route
path="/doctor/prescriptions"
element={<DoctorPrescriptions />}
/>
<Route
path="/doctor/lab-requests"
element={<DoctorLabRequests />}
/>
<Route
path="/doctor/schedule"
element={<DoctorSchedule />}
/>
<Route
path="/doctor/patient-profile/:patientId"
element={<DoctorPatientProfile />}
/>
</Route>

{/* ================= RECEPTIONIST ================= */}  

      <Route element={<ProtectedRoute roles={["RECEPTIONIST"]} />}>  
        <Route  
          path="/receptionist"  
          element={  
            <Dashboard  
              title="Receptionist Dashboard"  
              subtitle="Patient registrations and appointments."  
              endpointKey="receptionistDashboard"  
            />  
          }  
        />  
        <Route

path="/receptionist/appointments"
element={<ReceptionistAppointments />}
/>
</Route>

{/* ================= LAB TECHNICIAN ================= */}  

      <Route element={<ProtectedRoute roles={["LAB_TECHNICIAN"]} />}>  
        <Route  
          path="/lab-technician"  
          element={  
            <Dashboard  
              title="Lab Technician Dashboard"  
              subtitle="Manage laboratory workflow."  
              endpointKey="labTechnicianDashboard"  
            />  
          }  
        />  
         <Route  
path="/lab-technician/requests"  
element={<LabTechnicianRequests />}

/>
<Route
path="/lab-technician/active-requests"
element={<LabTechnicianActiveRequests />}

/>
<Route
path="/lab-technician/report/:requestId"
element={<LabTechnicianUploadReport />}
/>
<Route
path="/lab-technician/uploaded-reports"
element={<LabTechnicianUploadedReports />}
/>

</Route>

<Route element={<ProtectedRoute roles={["PHARMACIST"]} />}>

<Route
path="/pharmacy/dashboard"
element={<PharmacyDashboard />}
/>

<Route
path="/pharmacy/pending-prescriptions"
element={<PharmacyPendingPrescriptions />}
/>

<Route
path="/pharmacy/prescription/:prescriptionId"
element={<PharmacyPrescriptionDetails />}
/>
<Route
path="/pharmacy/dispensed-prescriptions"
element={<PharmacyDispensedPrescriptions />}
/>
<Route
path="/pharmacy/my-dispensed"
element={<PharmacyMyDispensed />}
/>
</Route>
<Route element={<ProtectedRoute roles={["BILLING_STAFF"]} />}>

<Route
path="/billing/dashboard"
element={
<Dashboard  
title="Billing Dashboard"  
subtitle="Manage hospital billing and revenue."  
endpointKey="billingDashboard"  
/>
}
/>

<Route
path="/billing/all-bills"
element={<AllBills />}
/>
<Route
path="/billing/patient-history"
element={<PatientHistory />}
/>

</Route>  {/* ================= COMMON ================= */}  

     <Route

element={
<ProtectedRoute
roles={["ADMIN", "DOCTOR", "RECEPTIONIST"]}
/>
}

> 

<Route
path="/patients"
element={
<ResourcePage  
resourceKey="patients"  
description="Register and manage patients."  
/>
}
/>

<Route
path="/appointments"
element={
<ResourcePage  
resourceKey="appointments"  
description="Manage appointments."  
/>
}
/>
</Route>

<Route
element={
<ProtectedRoute
roles={["ADMIN", "DOCTOR"]}
/>
}

> 

<Route
path="/medical-notes"
element={
<ResourcePage  
resourceKey="medicalNotes"  
description="Manage medical notes."  
/>
}
/>
</Route>

<Route  
        path="/billing"  
        element={  
          <ResourcePage  
            resourceKey="billing"  
            title="Billing"  
            description="Generate patient bills."  
          />  
        }  
      />  

      <Route  
        path="/pharmacy"  
        element={  
          <ResourcePage  
            resourceKey="prescriptions"  
            title="Pharmacy"  
            description="Dispense medicines."  
            allowCreate={false}  
          />  
        }  
      />  

      <Route  
        path="/laboratory"  
        element={  
          <ResourcePage  
            resourceKey="labRequests"  
            title="Laboratory"  
            description="Manage lab requests."  
          />  

        }  
          
          
      />  

      

      <Route  
        path="/reports"  
        element={  
          <Dashboard  
            title="Reports"  
            subtitle="Hospital reports and analytics."  
            endpointKey="adminDashboard"  
          />  
        }  
      />  

      <Route path="/profile" element={<Profile />} />  
      <Route path="/settings" element={<Settings />} />  

    </Route>  
  </Route>  

  <Route path="*" element={<Navigate to="/login" replace />} />  
</Routes>

);
}