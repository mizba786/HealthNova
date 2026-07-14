import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import { api } from "../api/client";

export default function DoctorLabRequests() {

  const { user } = useAuth();

  const [requests, setRequests] = useState([]);
  const [tests, setTests] = useState([]);

  const [form, setForm] = useState({
    appointmentId: "",
    labTestId: "",
    priority: "NORMAL"
  });

  useEffect(() => {

    if (user?.name) {
      loadRequests();
    }

    loadTests();

  }, [user]);

  async function loadRequests() {

    try {

      const res = await api.get(
        `/api/lab-requests/doctor/${encodeURIComponent(user.name)}`
      );

      setRequests(res.data);

    } catch (err) {

      console.error(err);

    }

  }

  async function loadTests() {

    try {

      const res = await api.get("/api/lab-test-master");

      setTests(res.data);

    } catch (err) {

      console.error(err);

    }

  }

  async function saveRequest(e) {

    e.preventDefault();

    try {

      await api.post(
        "/api/lab-requests",
        form
      );

      alert("Lab Request Created");

      setForm({
        appointmentId: "",
        labTestId: "",
        priority: "NORMAL"
      });

      loadRequests();

    } catch (err) {

      alert(
        err.response?.data || "Error"
      );

    }

  }

  return (

    <div className="space-y-8">

      <h1 className="text-3xl font-bold">
        Lab Requests
      </h1>

      <form
        onSubmit={saveRequest}
        className="space-y-3 rounded-lg bg-white p-6 shadow"
      >

        <input
          className="w-full rounded border p-2"
          placeholder="Appointment ID"
          value={form.appointmentId}
          onChange={(e)=>
            setForm({
              ...form,
              appointmentId:e.target.value
            })
          }
        />

        <select
          className="w-full rounded border p-2"
          value={form.labTestId}
          onChange={(e)=>
            setForm({
              ...form,
              labTestId:e.target.value
            })
          }
        >

          <option value="">
            Select Lab Test
          </option>

          {tests.map(t=>(
            <option
              key={t.labTestId || t.id}
              value={t.labTestId}
            >
              {t.testName || t.labTestName}
            </option>
          ))}

        </select>

        <select
          className="w-full rounded border p-2"
          value={form.priority}
          onChange={(e)=>
            setForm({
              ...form,
              priority:e.target.value
            })
          }
        >

          <option value="LOW">LOW</option>
          <option value="NORMAL">NORMAL</option>
          <option value="HIGH">HIGH</option>

        </select>

        <button
          className="rounded bg-blue-600 px-4 py-2 text-white"
        >
          Create Lab Request
        </button>

      </form>

      <div className="overflow-x-auto rounded-lg bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3">Request ID</th>

              <th className="p-3">Patient</th>

              <th className="p-3">Lab Test</th>

              <th className="p-3">Priority</th>

              <th className="p-3">Status</th>

            </tr>

          </thead>

          <tbody>

            {requests.map(r=>(

              <tr
                key={r.requestId}
                className="border-b"
              >

                <td className="p-3">
                  {r.requestId}
                </td>

                <td className="p-3">
                  {r.patientName}
                </td>

                <td className="p-3">
  {r.testName}
</td>
                <td className="p-3">
                  {r.priority}
                </td>

                <td className="p-3">
                  {r.status}
                </td>

              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </div>

  );

}