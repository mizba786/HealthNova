import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function BillingDashboard() {

  const [dashboard, setDashboard] = useState({
    totalBills: 0,
    paidBills: 0,
    pendingPayments: 0,
    todayBills: 0,
    totalRevenue: 0,
    todayRevenue: 0,
  });

  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadDashboard();
  }, []);

  async function loadDashboard() {

    try {

      const res = await api.get("/api/billing/dashboard");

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
        Loading Billing Dashboard...
      </div>
    );

  }

  return (

    <div className="space-y-8">

      <div>

        <h1 className="text-3xl font-bold">
          Billing Dashboard
        </h1>

        <p className="text-slate-500">
          Hospital Billing Overview
        </p>

      </div>

      <div className="grid grid-cols-1 md:grid-cols-2 lg:grid-cols-3 gap-6">

        <div className="rounded-xl bg-blue-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Total Bills
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.totalBills}
          </p>
        </div>

        <div className="rounded-xl bg-green-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Paid Bills
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.paidBills}
          </p>
        </div>

        <div className="rounded-xl bg-red-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Pending Payments
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.pendingPayments}
          </p>
        </div>

        <div className="rounded-xl bg-yellow-500 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Today's Bills
          </h2>
          <p className="mt-4 text-4xl font-bold">
            {dashboard.todayBills}
          </p>
        </div>

        <div className="rounded-xl bg-indigo-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Total Revenue
          </h2>
          <p className="mt-4 text-4xl font-bold">
            ₹ {dashboard.totalRevenue}
          </p>
        </div>

        <div className="rounded-xl bg-purple-600 p-6 text-white shadow">
          <h2 className="text-lg font-semibold">
            Today's Revenue
          </h2>
          <p className="mt-4 text-4xl font-bold">
            ₹ {dashboard.todayRevenue}
          </p>
        </div>

      </div>

    </div>

  );

}