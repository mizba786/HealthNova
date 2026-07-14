import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { api } from "../api/client";

export default function LabTechnicianActiveRequests() {

  const navigate = useNavigate();

  const [requests, setRequests] = useState([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadRequests();
  }, []);

  async function loadRequests() {

    try {

      const res = await api.get(
        "/api/lab-requests/in-progress"
      );

      setRequests(res.data);

    } catch (err) {

      console.error(err);

    } finally {

      setLoading(false);

    }

  }

  if (loading) {

    return (
      <div className="p-8 text-center">
        Loading Active Requests...
      </div>
    );

  }

  return (

    <div className="space-y-6">

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-3xl font-bold">
            My Active Requests
          </h1>

          <p className="text-slate-500">
            Upload reports for accepted lab requests.
          </p>

        </div>

        <button
          onClick={loadRequests}
          className="rounded bg-slate-700 px-4 py-2 text-white"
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
                  No Active Requests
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

                    <span className="rounded-full bg-blue-100 px-3 py-1 text-sm font-semibold text-blue-700">

                      {request.status}

                    </span>

                  </td>

                  <td className="p-3 text-center">

                    <button
                      onClick={() =>
                        navigate(
                          `/lab-technician/report/${request.requestId}`
                        )
                      }
                      className="rounded bg-green-600 px-4 py-2 text-white hover:bg-green-700"
                    >
                      Upload Report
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