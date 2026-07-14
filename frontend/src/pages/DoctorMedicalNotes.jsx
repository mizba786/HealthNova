import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import { api } from "../api/client";

export default function DoctorMedicalNotes() {
  const { user } = useAuth();

  const [notes, setNotes] = useState([]);

  const [form, setForm] = useState({
    appointmentId: "",
    chiefComplaint: "",
    vitals: "",
    examination: "",
    assessment: "",
    plan: ""
  });

  useEffect(() => {
    if (user?.name) {
      loadNotes();
    }
  }, [user]);

  async function loadNotes() {
    try {
      const res = await api.get(
        `/api/medical-notes/doctor/${encodeURIComponent(user.name)}`
      );

      setNotes(res.data);
    } catch (err) {
      console.error(err);
    }
  }

  async function saveNote(e) {
    e.preventDefault();

    try {
      await api.post("/api/medical-notes", form);

      setForm({
        appointmentId: "",
        chiefComplaint: "",
        vitals: "",
        examination: "",
        assessment: "",
        plan: ""
      });

      loadNotes();
    } catch (err) {
      console.error(err);
    }
  }

  return (
    <div className="space-y-8">

      <h1 className="text-3xl font-bold">
        Medical Notes
      </h1>

      <form
        onSubmit={saveNote}
        className="space-y-3 rounded-lg bg-white p-6 shadow"
      >

        <input
          className="w-full rounded border p-2"
          placeholder="Appointment ID"
          value={form.appointmentId}
          onChange={(e) =>
            setForm({
              ...form,
              appointmentId: e.target.value
            })
          }
        />

        <textarea
          className="w-full rounded border p-2"
          placeholder="Chief Complaint"
          value={form.chiefComplaint}
          onChange={(e) =>
            setForm({
              ...form,
              chiefComplaint: e.target.value
            })
          }
        />

        <textarea
          className="w-full rounded border p-2"
          placeholder="Vitals"
          value={form.vitals}
          onChange={(e) =>
            setForm({
              ...form,
              vitals: e.target.value
            })
          }
        />

        <textarea
          className="w-full rounded border p-2"
          placeholder="Examination"
          value={form.examination}
          onChange={(e) =>
            setForm({
              ...form,
              examination: e.target.value
            })
          }
        />

        <textarea
          className="w-full rounded border p-2"
          placeholder="Assessment"
          value={form.assessment}
          onChange={(e) =>
            setForm({
              ...form,
              assessment: e.target.value
            })
          }
        />

        <textarea
          className="w-full rounded border p-2"
          placeholder="Plan"
          value={form.plan}
          onChange={(e) =>
            setForm({
              ...form,
              plan: e.target.value
            })
          }
        />

        <button
          className="rounded bg-blue-600 px-4 py-2 text-white"
          type="submit"
        >
          Save Medical Note
        </button>

      </form>

      <div className="overflow-x-auto rounded-lg bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3">Note ID</th>

              <th className="p-3">Patient</th>

              <th className="p-3">Appointment</th>

              <th className="p-3">Chief Complaint</th>

              <th className="p-3">Created</th>

            </tr>

          </thead>

          <tbody>

            {notes.map((n) => (

              <tr
                key={n.noteId}
                className="border-b"
              >

                <td className="p-3">{n.noteId}</td>

                <td className="p-3">{n.patientName}</td>

                <td className="p-3">{n.appointmentId}</td>

                <td className="p-3">{n.chiefComplaint}</td>

                <td className="p-3">{n.createdAt}</td>

              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </div>
  );
}