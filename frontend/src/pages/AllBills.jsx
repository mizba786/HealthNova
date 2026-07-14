import { useEffect, useState } from "react";
import { FiRefreshCw, FiSearch, FiEye } from "react-icons/fi";
import { apiError } from "../api/client";
import { resourceApi } from "../api/services";
import Loading from "../components/Loading";

export default function AllBills() {

  const [bills, setBills] = useState([]);
  const [filteredBills, setFilteredBills] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  const [search, setSearch] = useState("");
  const [statusFilter, setStatusFilter] = useState("ALL");
const [selectedBill, setSelectedBill] = useState(null);
const [showModal, setShowModal] = useState(false);
  async function loadBills() {

    setLoading(true);
    setError("");

    try {

      const data = await resourceApi.list("billing");

      const list = Array.isArray(data) ? data : [];

      setBills(list);
      setFilteredBills(list);

    } catch (err) {

      setError(apiError(err));

    } finally {

      setLoading(false);

    }
  }

  useEffect(() => {
    loadBills();
  }, []);

  useEffect(() => {

    let result = [...bills];

    if (search.trim()) {

      result = result.filter((bill) =>
        bill.billId?.toLowerCase().includes(search.toLowerCase()) ||
        bill.patientName?.toLowerCase().includes(search.toLowerCase())
      );

    }

    if (statusFilter !== "ALL") {

      result = result.filter(
        (bill) => bill.paymentStatus === statusFilter
      );

    }

    setFilteredBills(result);

  }, [search, statusFilter, bills]);

  return (

    <section className="space-y-6">

      {/* Header */}

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-2xl font-bold text-slate-900">
            All Bills
          </h1>

          <p className="text-sm text-slate-500">
            View all generated patient bills.
          </p>

        </div>

        <button
          onClick={loadBills}
          className="btn-secondary"
        >
          <FiRefreshCw />
          Refresh
        </button>

      </div>

      {/* Error */}

      {error && (

        <div className="rounded-lg bg-red-100 p-4 text-red-700">
          {error}
        </div>

      )}

      {/* Search */}

      <div className="grid gap-4 md:grid-cols-2">

        <div className="relative">

          <FiSearch className="absolute left-3 top-3 text-slate-400" />

          <input
            type="text"
            placeholder="Search Bill ID or Patient Name"
            value={search}
            onChange={(e) => setSearch(e.target.value)}
            className="form-field pl-10"
          />

        </div>

        <select
          className="form-field"
          value={statusFilter}
          onChange={(e) =>
            setStatusFilter(e.target.value)
          }
        >
          <option value="ALL">All Status</option>
          <option value="PAID">Paid</option>
          <option value="PENDING">Pending</option>
        </select>

      </div>

      {/* Table */}

      {loading ? (

        <Loading label="Loading bills..." />

      ) : (

        <div className="overflow-hidden rounded-xl border border-slate-200 bg-white shadow-sm">

          <table className="min-w-full">

            <thead className="bg-slate-100">

              <tr>

                <th className="px-5 py-3 text-left">
                  Bill ID
                </th>

                <th className="px-5 py-3 text-left">
                  Patient
                </th>

                <th className="px-5 py-3 text-left">
                  Amount
                </th>

                <th className="px-5 py-3 text-left">
                  Payment
                </th>

                <th className="px-5 py-3 text-left">
                  Status
                </th>

                <th className="px-5 py-3 text-left">
                  Action
                </th>

              </tr>

            </thead>

            <tbody>

              {/* Part 2 */}
              {filteredBills.length === 0 ? (

  <tr>
    <td
      colSpan="6"
      className="px-6 py-10 text-center text-slate-500"
    >
      No bills found.
    </td>
  </tr>

) : (

  filteredBills.map((bill) => (

    <tr
      key={bill.billId}
      className="border-t hover:bg-slate-50"
    >

      <td className="px-5 py-4 font-semibold">
        {bill.billId}
      </td>

      <td className="px-5 py-4">
        {bill.patientName}
      </td>

      <td className="px-5 py-4 font-semibold">
        ₹{Number(bill.totalAmount).toLocaleString("en-IN")}
      </td>

      <td className="px-5 py-4">
        {bill.paymentMethod}
      </td>

      <td className="px-5 py-4">

        <span
          className={`rounded-full px-3 py-1 text-xs font-bold ${
            bill.paymentStatus === "PAID"
              ? "bg-green-100 text-green-700"
              : "bg-red-100 text-red-700"
          }`}
        >
          {bill.paymentStatus}
        </span>

      </td>

      <td className="px-5 py-4">

        <button
          className="btn-primary flex items-center gap-2"
         onClick={() => {
  setSelectedBill(bill);
  setShowModal(true);
}}
        >
          <FiEye />
          View
        </button>

      </td>

    </tr>

  ))

)}

            </tbody>

          </table>

        </div>

      )}
{showModal && selectedBill && (

<div className="fixed inset-0 z-50 flex items-center justify-center bg-black/40">

  <div className="w-full max-w-2xl rounded-xl bg-white p-6 shadow-2xl">

    <div className="mb-6 flex items-center justify-between">

      <h2 className="text-2xl font-bold">
        Bill Details
      </h2>

      <button
        onClick={() => setShowModal(false)}
        className="rounded-lg bg-red-500 px-3 py-1 text-white"
      >
        ✕
      </button>

    </div>

    <div className="grid grid-cols-2 gap-4">

      <div>
        <p className="text-sm text-slate-500">
          Bill ID
        </p>

        <p className="font-semibold">
          {selectedBill.billId}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Patient Name
        </p>

        <p className="font-semibold">
          {selectedBill.patientName}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Appointment ID
        </p>

        <p className="font-semibold">
          {selectedBill.appointmentId}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Payment Method
        </p>

        <p className="font-semibold">
          {selectedBill.paymentMethod}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Consultation Fee
        </p>

        <p className="font-semibold">
          ₹{selectedBill.consultationFee}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Lab Charges
        </p>

        <p className="font-semibold">
          ₹{selectedBill.labCharges}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Medicine Charges
        </p>

        <p className="font-semibold">
          ₹{selectedBill.medicineCharges}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Extra Charges
        </p>

        <p className="font-semibold">
          ₹{selectedBill.extraCharges}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Discount
        </p>

        <p className="font-semibold">
          ₹{selectedBill.discount}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Total Amount
        </p>

        <p className="text-lg font-bold text-green-600">
          ₹{selectedBill.totalAmount}
        </p>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Payment Status
        </p>

        <span
          className={`rounded-full px-3 py-1 text-xs font-bold ${
            selectedBill.paymentStatus === "PAID"
              ? "bg-green-100 text-green-700"
              : "bg-red-100 text-red-700"
          }`}
        >
          {selectedBill.paymentStatus}
        </span>
      </div>

      <div>
        <p className="text-sm text-slate-500">
          Generated By
        </p>

        <p className="font-semibold">
          {selectedBill.generatedBy}
        </p>
      </div>

    </div>

    <div className="mt-8 flex justify-end">

      <button
        onClick={() => setShowModal(false)}
        className="btn-primary"
      >
        Close
      </button>

    </div>

  </div>

</div>

)}
    </section>

  );

}