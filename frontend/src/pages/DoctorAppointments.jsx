import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import { api } from "../api/client";

export default function DoctorAppointments() {
  const { user } = useAuth();

  const [appointments, setAppointments] = useState([]);

  useEffect(() => {
    if (user?.name) {
      loadAppointments();
    }
  }, [user]);

  async function loadAppointments() {
    try {
      const res = await api.get(
        `/api/doctors/appointments/${encodeURIComponent(user.name)}`
      );

      setAppointments(res.data);
    } catch (err) {
      console.error(err);
    }
  }

  async function completeAppointment(id) {
    try {
      await api.put(`/api/appointments/complete/${id}`);

      loadAppointments();
    } catch (err) {
      console.error(err);
    }
  }

  return (
    <div className="space-y-6">

      <h1 className="text-3xl font-bold">
        My Appointments
      </h1>

      <div className="overflow-x-auto rounded-lg bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3">Appointment ID</th>

              <th className="p-3">Patient ID</th>

              <th className="p-3">Patient Name</th>

              <th className="p-3">Date</th>

              <th className="p-3">Time</th>

              <th className="p-3">Reason</th>

              <th className="p-3">Status</th>

              <th className="p-3">Action</th>

            </tr>

          </thead>

          <tbody>

            {appointments.map((a) => (

              <tr
                key={a.appointmentId}
                className="border-b"
              >

                <td className="p-3">{a.appointmentId}</td>

                <td className="p-3">{a.patientId}</td>

                <td className="p-3">{a.patientName}</td>

                <td className="p-3">{a.appointmentDate}</td>

                <td className="p-3">{a.appointmentTime}</td>

                <td className="p-3">{a.reason}</td>

                <td className="p-3">{a.status}</td>

                <td className="p-3">

                  {a.status !== "COMPLETED" && (

                    <button
                      className="rounded bg-green-600 px-3 py-1 text-white"
                      onClick={() =>
                        completeAppointment(
                          a.appointmentId
                        )
                      }
                    >
                      Complete
                    </button>

                  )}

                </td>

              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </div>
  );
}