import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import { api } from "../api/client";
import { Link } from "react-router-dom";
export default function DoctorPatients() {
  const { user } = useAuth();

  const [patients, setPatients] = useState([]);

  useEffect(() => {
    if (user?.name) {
      loadPatients();
    }
  }, [user]);

  async function loadPatients() {
    try {
      const res = await api.get(
        `/api/doctors/patients/${encodeURIComponent(user.name)}`
      );

      setPatients(res.data);
    } catch (err) {
      console.error(err);
    }
  }

  return (
    <div className="space-y-6">

      <h1 className="text-3xl font-bold">
        My Patients
      </h1>

      <div className="overflow-x-auto rounded-lg bg-white shadow">

      <table className="min-w-full">

  <thead className="bg-slate-100">

    <tr>

      <th className="p-3">Patient ID</th>

      <th className="p-3">Name</th>

      <th className="p-3">Age</th>

      <th className="p-3">Gender</th>

      <th className="p-3">Phone</th>

      <th className="p-3">Blood Group</th>

      <th className="p-3">Action</th>

    </tr>

  </thead>

  <tbody>

    {patients.map((p) => (

      <tr
        key={p.patientId}
        className="border-b"
      >

        <td className="p-3">{p.patientId}</td>

        <td className="p-3">{p.name}</td>

        <td className="p-3">{p.age}</td>

        <td className="p-3">{p.gender}</td>

        <td className="p-3">{p.phoneNumber}</td>

        <td className="p-3">{p.bloodGroup}</td>

        <td className="p-3">

          <Link
            to={`/doctor/patient-profile/${p.patientId}`}
            className="rounded bg-blue-600 px-3 py-1 text-white hover:bg-blue-700"
          >
            View Profile
          </Link>

        </td>

      </tr>

    ))}

  </tbody>

</table>
      </div>

    </div>
  );
}