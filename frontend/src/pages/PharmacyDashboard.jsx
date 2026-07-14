import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function PharmacyDashboard() {

  const [dashboard, setDashboard] = useState({
    totalMedicines: 0,
    availableMedicines: 0,
    outOfStockMedicines: 0,
    lowStockMedicines: 0,
    pendingPrescriptions: 0,
    dispensedPrescriptions: 0,
  });

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboard();
  }, []);

  async function loadDashboard() {
    try {

      const res = await api.get("/api/prescriptions/dashboard");

      setDashboard(res.data);

    } catch (err) {

      console.error(err);
      alert("Failed to load dashboard");

    } finally {

      setLoading(false);

    }
  }

  if (loading) {
    return (
      <div className="p-8 text-center">
        Loading Dashboard...
      </div>
    );
  }

  return (

    <div className="space-y-8">

      <div>

        <h1 className="text-3xl font-bold">
          Pharmacy Dashboard
        </h1>

        <p className="text-slate-500">
          Pharmacy Overview
        </p>

      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

        <div className="rounded-xl bg-blue-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Total Medicines
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.totalMedicines}
          </p>
        </div>

        <div className="rounded-xl bg-green-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Available Medicines
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.availableMedicines}
          </p>
        </div>

        <div className="rounded-xl bg-red-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Out Of Stock
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.outOfStockMedicines}
          </p>
        </div>

        <div className="rounded-xl bg-yellow-500 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Low Stock
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.lowStockMedicines}
          </p>
        </div>

        <div className="rounded-xl bg-indigo-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Pending Prescriptions
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.pendingPrescriptions}
          </p>
        </div>

        <div className="rounded-xl bg-purple-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Dispensed Prescriptions
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.dispensedPrescriptions}
          </p>
        </div>

      </div>

    </div>

  );

}