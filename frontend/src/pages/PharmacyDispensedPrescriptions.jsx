import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function PharmacyDispensedPrescriptions() {

  const [prescriptions, setPrescriptions] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadPrescriptions();
  }, []);

  async function loadPrescriptions() {

    try {

      const res = await api.get(
        "/api/prescriptions/dispensed"
      );

      setPrescriptions(res.data);

    } catch (err) {

      console.error(err);

      alert("Failed to load dispensed prescriptions.");

    } finally {

      setLoading(false);

    }

  }

  if (loading) {

    return (
      <div className="p-8 text-center">
        Loading Dispensed Prescriptions...
      </div>
    );

  }

  return (

    <div className="space-y-6">

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-3xl font-bold">
            Dispensed Prescriptions
          </h1>

          <p className="text-slate-500">
            All dispensed prescriptions.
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
                Dispensed By
              </th>

              <th className="p-3 text-left">
                Status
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
                  No Dispensed Prescriptions
                </td>

              </tr>

            ) : (

              prescriptions.map((p) => (

                <tr
                  key={p.prescriptionId}
                  className="border-b hover:bg-slate-50"
                >

                  <td className="p-3">
                    {p.prescriptionId}
                  </td>

                  <td className="p-3">
                    {p.patientName}
                  </td>

                  <td className="p-3">
                    {p.doctorName}
                  </td>

                  <td className="p-3">
                    {p.dispensedBy}
                  </td>

                  <td className="p-3">

                    <span className="rounded-full bg-green-100 px-3 py-1 text-sm font-semibold text-green-700">
                      {p.status}
                    </span>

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