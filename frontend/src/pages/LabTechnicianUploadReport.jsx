import { useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { api } from "../api/client";

export default function LabTechnicianUploadReport() {

  const { requestId } = useParams();
  const navigate = useNavigate();

  const [reportResult, setReportResult] = useState("");
  const [remarks, setRemarks] = useState("");
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {

    e.preventDefault();

    if (!reportResult.trim()) {
      alert("Please enter the test result.");
      return;
    }

    try {

      setLoading(true);

      await api.post("/api/lab-reports", {
        requestId,
        testResult: reportResult,
        remarks
      });

      alert(" lab Report Uploaded Successfully");

      navigate("/lab-technician/uploaded-reports");

    } catch (err) {

      alert(
        err.response?.data || "Failed to upload report."
      );

    } finally {

      setLoading(false);

    }

  }

  return (

    <div className="max-w-4xl mx-auto p-6">

      <div className="rounded-xl bg-white shadow-lg p-8">

        <h1 className="text-3xl font-bold mb-2">
          Upload Laboratory Report
        </h1>

        <p className="text-slate-500 mb-8">
          Complete the laboratory report for this request.
        </p>

        <form
          onSubmit={handleSubmit}
          className="space-y-6"
        >

          <div>

            <label className="block font-semibold mb-2">
              Request ID
            </label>

            <input
              type="text"
              value={requestId}
              disabled
              className="w-full rounded border bg-slate-100 p-3"
            />

          </div>

          <div>

            <label className="block font-semibold mb-2">
              Test Result
            </label>

            <textarea
              rows="6"
              value={reportResult}
              onChange={(e) =>
                setReportResult(e.target.value)
              }
              placeholder="Enter laboratory findings..."
              className="w-full rounded border p-3"
              required
            />

          </div>

          <div>

            <label className="block font-semibold mb-2">
              Remarks
            </label>

            <textarea
              rows="4"
              value={remarks}
              onChange={(e) =>
                setRemarks(e.target.value)
              }
              placeholder="Enter additional remarks..."
              className="w-full rounded border p-3"
            />

          </div>

          <div className="flex justify-end gap-4">

            <button
              type="button"
              onClick={() =>
                navigate("/lab-technician/active-requests")
              }
              className="rounded bg-slate-500 px-6 py-3 text-white hover:bg-slate-600"
            >
              Cancel
            </button>

            <button
              type="submit"
              disabled={loading}
              className="rounded bg-green-600 px-6 py-3 text-white hover:bg-green-700 disabled:bg-green-400"
            >
              {loading ? "Uploading..." : "Upload Report"}
            </button>

          </div>

        </form>

      </div>

    </div>

  );

}