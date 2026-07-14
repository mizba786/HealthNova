import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { api } from "../api/client";

export default function PharmacyPrescriptionDetails() {

  const { prescriptionId } = useParams();

  const navigate = useNavigate();

  const [items, setItems] = useState([]);

  const [loading, setLoading] = useState(true);

  useEffect(() => {

    loadItems();

  }, []);

  async function loadItems() {

    try {

      const res = await api.get(
        `/api/prescriptions/${prescriptionId}/items`
      );

      setItems(res.data);

    } catch (err) {

      console.error(err);

      alert("Failed to load medicines.");

    } finally {

      setLoading(false);

    }

  }

  async function dispensePrescription() {

    try {

      await api.put(
        `/api/prescriptions/dispense/${prescriptionId}`
      );

      alert("Prescription Dispensed Successfully");

      navigate("/pharmacy/dispensed-prescriptions");

    } catch (err) {

      alert(
        err.response?.data || "Failed to dispense prescription."
      );

    }

  }

  const totalAmount = items.reduce(
    (sum, item) => sum + item.totalPrice,
    0
  );

  if (loading) {

    return (
      <div className="p-8 text-center">
        Loading...
      </div>
    );

  }

  return (

    <div className="space-y-6">

      <div>

        <h1 className="text-3xl font-bold">
          Prescription Details
        </h1>

        <p className="text-slate-500">
          Prescription ID : {prescriptionId}
        </p>

      </div>

      <div className="overflow-x-auto rounded-xl bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3 text-left">
                Medicine
              </th>

              <th className="p-3 text-left">
                Quantity
              </th>

              <th className="p-3 text-left">
                Price
              </th>

              <th className="p-3 text-left">
                Total
              </th>

            </tr>

          </thead>

          <tbody>

            {items.length === 0 ? (

              <tr>

                <td
                  colSpan="4"
                  className="p-6 text-center text-slate-500"
                >
                  No Medicines Added
                </td>

              </tr>

            ) : (

              items.map((item) => (

                <tr
                  key={item.id}
                  className="border-b hover:bg-slate-50"
                >

                  <td className="p-3">
                    {item.medicineName}
                  </td>

                  <td className="p-3">
                    {item.quantity}
                  </td>

                  <td className="p-3">
                    ₹ {item.price}
                  </td>

                  <td className="p-3 font-semibold">
                    ₹ {item.totalPrice}
                  </td>

                </tr>

              ))

            )}

          </tbody>

        </table>

      </div>

      <div className="flex items-center justify-between rounded-xl bg-white p-6 shadow">

        <h2 className="text-2xl font-bold">
          Grand Total
        </h2>

        <h2 className="text-2xl font-bold text-green-600">
          ₹ {totalAmount}
        </h2>

      </div>

      <div className="flex justify-end">

        <button
          onClick={dispensePrescription}
          className="rounded bg-green-600 px-6 py-3 text-white hover:bg-green-700"
        >
          Dispense Prescription
        </button>

      </div>

    </div>

  );

}