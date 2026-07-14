import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/client";

export default function PharmacyPendingPrescriptions() {

  const navigate = useNavigate();

  const [prescriptions, setPrescriptions] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadPrescriptions();
  }, []);

  async function loadPrescriptions() {

    try {

      const res = await api.get(
        "/api/prescriptions/pending"
      );

      setPrescriptions(res.data);

    } catch (err) {

      console.error(err);

      alert("Failed to load prescriptions");

    } finally {

      setLoading(false);

    }

  }

  if (loading) {

    return (
      <div className="p-8 text-center">
        Loading Pending Prescriptions...
      </div>
    );

  }

  return (

    <div className="space-y-6">

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-3xl font-bold">
            Pending Prescriptions
          </h1>

          <p className="text-slate-500">
            Prescriptions waiting to be dispensed.
          </p>

        </div>

        <button
          onClick={loadPrescriptions}
          className="rounded bg-slate-700 px-4 py-2 text-white"
        >
          Refresh
        </button>

      </div>

      <div className="overflow-x-auto rounded-xl bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3 text-left">
                Prescription ID
              </th>

              <th className="p-3 text-left">
                Patient
              </th>

              <th className="p-3 text-left">
                Doctor
              </th>

              <th className="p-3 text-left">
                Status
              </th>

              <th className="p-3 text-center">
                Action
              </th>

            </tr>

          </thead>

          <tbody>

            {prescriptions.length === 0 ? (

              <tr>

                <td
                  colSpan="5"
                  className="p-6 text-center text-slate-500"
                >
                  No Pending Prescriptions
                </td>

              </tr>

            ) : (

              prescriptions.map((prescription) => (

                <tr
                  key={prescription.prescriptionId}
                  className="border-b hover:bg-slate-50"
                >

                  <td className="p-3 font-medium">
                    {prescription.prescriptionId}
                  </td>

                  <td className="p-3">
                    {prescription.patientName}
                  </td>

                  <td className="p-3">
                    {prescription.doctorName}
                  </td>

                  <td className="p-3">

                    <span className="rounded-full bg-yellow-100 px-3 py-1 text-sm font-semibold text-yellow-700">
                      {prescription.status}
                    </span>

                  </td>

                  <td className="p-3 text-center">

                    <button
                      onClick={() =>
                        navigate(
                          `/pharmacy/prescription/${prescription.prescriptionId}`
                        )
                      }
                      className="rounded bg-blue-600 px-4 py-2 text-white hover:bg-blue-700"
                    >
                      View Medicines
                    </button>

                  </td>

                </tr>

              ))

            )}

          </tbody>

        </table>

      </div>

    </div>

  );

}