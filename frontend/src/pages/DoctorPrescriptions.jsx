import { useEffect, useState } from "react";
import { useAuth } from "../context/AuthContext";
import { api } from "../api/client";

export default function DoctorPrescriptions() {

  const { user } = useAuth();

  const [prescriptions, setPrescriptions] = useState([]);
  const [medicines, setMedicines] = useState([]);

  const [prescriptionForm, setPrescriptionForm] = useState({
    appointmentId: ""
  });

  const [medicineForm, setMedicineForm] = useState({
    prescriptionId: "",
    medicineId: "",
    quantity: 1
  });

  useEffect(() => {
    loadPrescriptions();
    loadMedicines();
  }, []);

  async function loadPrescriptions() {
    try {

      const res = await api.get("/api/prescriptions");

      const mine = res.data.filter(
        p => p.doctorName === user?.name
      );

      setPrescriptions(mine);

    } catch (err) {
      console.error(err);
    }
  }

  async function loadMedicines() {
    try {

      const res = await api.get("/api/medicines");

      setMedicines(res.data);

    } catch (err) {
      console.error(err);
    }
  }

  async function createPrescription(e) {

    e.preventDefault();

    try {

      await api.post(
        "/api/prescriptions",
        prescriptionForm
      );

      setPrescriptionForm({
        appointmentId: ""
      });

      loadPrescriptions();

      alert("Prescription Created");

    } catch (err) {

      alert(
        err.response?.data || "Error"
      );

    }

  }

  async function addMedicine(e) {

    e.preventDefault();

    try {

      await api.post(
        "/api/prescriptions/add-medicine",
        medicineForm
      );

      setMedicineForm({
        prescriptionId: "",
        medicineId: "",
        quantity: 1
      });

      alert("Medicine Added");

    } catch (err) {

      alert(
        err.response?.data || "Error"
      );

    }

  }

  return (

    <div className="space-y-8">

      <h1 className="text-3xl font-bold">
        Prescriptions
      </h1>

      <div className="rounded-lg bg-white p-6 shadow">

        <h2 className="mb-4 text-xl font-semibold">
          Create Prescription
        </h2>

        <form
          onSubmit={createPrescription}
          className="space-y-3"
        >

          <input
            className="w-full rounded border p-2"
            placeholder="Appointment ID"
            value={prescriptionForm.appointmentId}
            onChange={(e)=>
              setPrescriptionForm({
                appointmentId:e.target.value
              })
            }
          />

          <button
            className="rounded bg-blue-600 px-4 py-2 text-white"
          >
            Create Prescription
          </button>

        </form>

      </div>

      <div className="rounded-lg bg-white p-6 shadow">

        <h2 className="mb-4 text-xl font-semibold">
          Add Medicine
        </h2>

        <form
          onSubmit={addMedicine}
          className="space-y-3"
        >

          <input
            className="w-full rounded border p-2"
            placeholder="Prescription ID"
            value={medicineForm.prescriptionId}
            onChange={(e)=>
              setMedicineForm({
                ...medicineForm,
                prescriptionId:e.target.value
              })
            }
          />

          <select
            className="w-full rounded border p-2"
            value={medicineForm.medicineId}
            onChange={(e)=>
              setMedicineForm({
                ...medicineForm,
                medicineId:e.target.value
              })
            }
          >

            <option value="">
              Select Medicine
            </option>

            {medicines.map(m=>(
              <option
                key={m.medicineId}
                value={m.medicineId}
              >
                {m.medicineName}
              </option>
            ))}

          </select>

          <input
            type="number"
            className="w-full rounded border p-2"
            value={medicineForm.quantity}
            onChange={(e)=>
              setMedicineForm({
                ...medicineForm,
                quantity:e.target.value
              })
            }
          />

          <button
            className="rounded bg-green-600 px-4 py-2 text-white"
          >
            Add Medicine
          </button>

        </form>

      </div>

      <div className="rounded-lg bg-white shadow overflow-x-auto">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3">Prescription ID</th>

              <th className="p-3">Patient</th>

              <th className="p-3">Appointment</th>

              <th className="p-3">Status</th>

              <th className="p-3">Created</th>

            </tr>

          </thead>

          <tbody>

            {prescriptions.map(p=>(

              <tr
                key={p.prescriptionId}
                className="border-b"
              >

                <td className="p-3">
                  {p.prescriptionId}
                </td>

                <td className="p-3">
                  {p.patientName}
                </td>

                <td className="p-3">
                  {p.appointmentId}
                </td>

                <td className="p-3">
                  {p.status}
                </td>

                <td className="p-3">
                  {p.createdAt}
                </td>

              </tr>

            ))}

          </tbody>

        </table>

      </div>

    </div>

  );

}