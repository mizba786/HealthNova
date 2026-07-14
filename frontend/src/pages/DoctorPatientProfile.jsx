import { useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { api } from "../api/client";

export default function DoctorPatientProfile() {

  const { patientId } = useParams();

  const [profile, setProfile] = useState(null);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadProfile();
  }, [patientId]);

  async function loadProfile() {

    try {

      const res = await api.get(
        `/api/doctors/patient-profile/${patientId}`
      );

      setProfile(res.data);

    } catch (err) {

      console.error(err);

      alert("Unable to load patient profile");

    } finally {

      setLoading(false);

    }

  }

  if (loading) {

    return (

      <div className="p-6 text-center text-lg">

        Loading Patient Profile...

      </div>

    );

  }

  if (!profile) {

    return (

      <div className="p-6 text-center text-red-600">

        Patient Profile Not Found

      </div>

    );

  }

  const patient = profile.patient;

  return (

    <div className="space-y-8">

      <h1 className="text-3xl font-bold">

        Patient Profile

      </h1>

      {/* =========================
          Patient Information
      ========================== */}

      <div className="rounded-xl bg-white p-6 shadow">

        <h2 className="mb-6 text-xl font-semibold">

          Patient Information

        </h2>

        <div className="grid grid-cols-1 gap-6 md:grid-cols-2">

          <div>

            <p className="text-gray-500">

              Patient ID

            </p>

            <h3 className="font-semibold">

              {patient.patientId}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Name

            </p>

            <h3 className="font-semibold">

              {patient.name}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Age

            </p>

            <h3 className="font-semibold">

              {patient.age}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Gender

            </p>

            <h3 className="font-semibold">

              {patient.gender}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Phone Number

            </p>

            <h3 className="font-semibold">

              {patient.phoneNumber}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Blood Group

            </p>

            <h3 className="font-semibold">

              {patient.bloodGroup}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Emergency Contact

            </p>

            <h3 className="font-semibold">

              {patient.emergencyContact}

            </h3>

          </div>

          <div>

            <p className="text-gray-500">

              Registered At

            </p>

            <h3 className="font-semibold">

              {patient.registeredAt}

            </h3>

          </div>

          <div className="md:col-span-2">

            <p className="text-gray-500">

              Address

            </p>

            <h3 className="font-semibold">

              {patient.address}

            </h3>

          </div>

        </div>

      </div>

      {/* =========================
          Appointment History
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">

            Appointment History

          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">

                  Appointment ID

                </th>

                <th className="p-3 text-left">

                  Doctor

                </th>

                <th className="p-3 text-left">

                  Date

                </th>

                <th className="p-3 text-left">

                  Status

                </th>

              </tr>

            </thead>

            <tbody>

              {profile.appointments.map((appointment) => (

                <tr
                  key={appointment.appointmentId}
                  className="border-b"
                >

                  <td className="p-3">

                    {appointment.appointmentId}

                  </td>

                  <td className="p-3">

                    {appointment.doctorName}

                  </td>

                  <td className="p-3">

                    {appointment.appointmentDate}

                  </td>

                  <td className="p-3">

                    {appointment.status}

                  </td>

                </tr>

            ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Medical Notes
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">

            Medical Notes

          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Note ID
                </th>

                <th className="p-3 text-left">
                  Doctor
                </th>

                <th className="p-3 text-left">
                  Chief Complaint
                </th>

                <th className="p-3 text-left">
                  Assessment
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.medicalNotes.map((note) => (

                <tr
                  key={note.noteId}
                  className="border-b"
                >

                  <td className="p-3">
                    {note.noteId}
                  </td>

                  <td className="p-3">
                    {note.doctorName}
                  </td>

                  <td className="p-3">
                    {note.chiefComplaint}
                  </td>

                  <td className="p-3">
                    {note.assessment}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Prescriptions
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">

            Prescriptions

          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Prescription ID
                </th>

                <th className="p-3 text-left">
                  Doctor
                </th>

                <th className="p-3 text-left">
                  Status
                </th>

                <th className="p-3 text-left">
                  Created
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.prescriptions.map((prescription) => (

                <tr
                  key={prescription.prescriptionId}
                  className="border-b"
                >

                  <td className="p-3">
                    {prescription.prescriptionId}
                  </td>

                  <td className="p-3">
                    {prescription.doctorName}
                  </td>

                  <td className="p-3">
                    {prescription.status}
                  </td>

                  <td className="p-3">
                    {prescription.createdAt}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Prescription Medicines
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">

            Prescription Medicines

          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Prescription
                </th>

                <th className="p-3 text-left">
                  Medicine
                </th>

                <th className="p-3 text-left">
                  Quantity
                </th>

                <th className="p-3 text-left">
                  Price
                </th>

                <th className="p-3 text-left">
                  Total
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.prescriptionItems.map((item, index) => (

                <tr
                  key={index}
                  className="border-b"
                >

                  <td className="p-3">
                    {item.prescriptionId}
                  </td>

                  <td className="p-3">
                    {item.medicineName}
                  </td>

                  <td className="p-3">
                    {item.quantity}
                  </td>

                  <td className="p-3">
                    ₹{item.price}
                  </td>

                  <td className="p-3">
                    ₹{item.totalPrice}
                  </td>

                </tr>

            ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Lab Requests
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">
            Lab Requests
          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Request ID
                </th>

                <th className="p-3 text-left">
                  Test
                </th>

                <th className="p-3 text-left">
                  Priority
                </th>

                <th className="p-3 text-left">
                  Status
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.labRequests.map((request) => (

                <tr
                  key={request.requestId}
                  className="border-b"
                >

                  <td className="p-3">
                    {request.requestId}
                  </td>

                  <td className="p-3">
                    {request.testName}
                  </td>

                  <td className="p-3">
                    {request.priority}
                  </td>

                  <td className="p-3">
                    {request.status}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Lab Reports
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">
            Lab Reports
          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Report ID
                </th>

                <th className="p-3 text-left">
                  Test
                </th>

                <th className="p-3 text-left">
                  Result
                </th>

                <th className="p-3 text-left">
                  Remarks
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.labReports.map((report) => (

                <tr
                  key={report.reportId}
                  className="border-b"
                >

                  <td className="p-3">
                    {report.reportId}
                  </td>

                  <td className="p-3">
                    {report.testName}
                  </td>

                  <td className="p-3">
                    {report.testResult}
                  </td>

                  <td className="p-3">
                    {report.remarks}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

      {/* =========================
          Billing History
      ========================== */}

      <div className="rounded-xl bg-white shadow">

        <div className="border-b p-4">

          <h2 className="text-xl font-semibold">
            Billing History
          </h2>

        </div>

        <div className="overflow-x-auto">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="p-3 text-left">
                  Bill ID
                </th>

                <th className="p-3 text-left">
                  Total Amount
                </th>

                <th className="p-3 text-left">
                  Payment Status
                </th>

                <th className="p-3 text-left">
                  Payment Method
                </th>

              </tr>

            </thead>

            <tbody>

              {profile.bills.map((bill) => (

                <tr
                  key={bill.billId}
                  className="border-b"
                >

                  <td className="p-3">
                    {bill.billId}
                  </td>

                  <td className="p-3">
                    ₹{bill.totalAmount}
                  </td>

                  <td className="p-3">
                    {bill.paymentStatus}
                  </td>

                  <td className="p-3">
                    {bill.paymentMethod}
                  </td>

                </tr>

              ))}

            </tbody>

          </table>

        </div>

      </div>

    </div>

  );

}