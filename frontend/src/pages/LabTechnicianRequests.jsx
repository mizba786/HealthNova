import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/client";

export default function LabTechnicianRequests() {

  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadPendingRequests();
  }, []);

  async function loadPendingRequests() {

    try {

      const res = await api.get(
        "/api/lab-requests/pending"
      );

      setRequests(res.data);

    } catch (err) {

      console.error(err);

    } finally {

      setLoading(false);

    }

  }

  async function acceptRequest(requestId) {

    try {

      await api.put(
        `/api/lab-requests/${requestId}/accept`
      );

      alert("Request Accepted Successfully");

      navigate("/lab-technician/active-requests");

    } catch (err) {

      alert(
        err.response?.data || "Unable to accept request."
      );

    }

  }

  if (loading) {

    return (
      <div className="p-8 text-center">
        Loading Pending Requests...
      </div>
    );

  }

  return (

    <div className="space-y-6">

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-3xl font-bold">
            Pending Lab Requests
          </h1>

          <p className="text-slate-500">
            Accept a request before uploading a report.
          </p>

        </div>

        <button
          onClick={loadPendingRequests}
          className="rounded bg-slate-700 px-4 py-2 text-white hover:bg-slate-800"
        >
          Refresh
        </button>

      </div>

      <div className="overflow-x-auto rounded-xl bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3 text-left">Request ID</th>

              <th className="p-3 text-left">Patient</th>

              <th className="p-3 text-left">Doctor</th>

              <th className="p-3 text-left">Test</th>

              <th className="p-3 text-left">Priority</th>

              <th className="p-3 text-left">Status</th>

              <th className="p-3 text-center">Action</th>

            </tr>

          </thead>

          <tbody>

            {requests.length === 0 ? (

              <tr>

                <td
                  colSpan="7"
                  className="p-6 text-center text-slate-500"
                >
                  No Pending Requests
                </td>

              </tr>

            ) : (

              requests.map((request) => (

                <tr
                  key={request.requestId}
                  className="border-b hover:bg-slate-50"
                >

                  <td className="p-3 font-medium">
                    {request.requestId}
                  </td>

                  <td className="p-3">
                    {request.patientName}
                  </td>

                  <td className="p-3">
                    {request.doctorName}
                  </td>

                  <td className="p-3">
                    {request.testName}
                  </td>

                  <td className="p-3">
                    {request.priority}
                  </td>

                  <td className="p-3">

                    <span className="rounded-full bg-yellow-100 px-3 py-1 text-sm font-semibold text-yellow-700">

                      {request.status}

                    </span>

                  </td>

                  <td className="p-3 text-center">

                    <button
                      onClick={() =>
                        acceptRequest(request.requestId)
                      }
                      className="rounded bg-blue-600 px-4 py-2 text-white hover:bg-blue-700"
                    >
                      Accept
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