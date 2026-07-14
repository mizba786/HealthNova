import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function LabTechnicianUploadedReports() {

  const [reports, setReports] = useState([]);

  useEffect(() => {
    loadReports();
  }, []);

  async function loadReports() {

    try {

      const res = await api.get(
        "/api/lab-reports/my-reports"
      );

      setReports(res.data);

    } catch (err) {

      console.error(err);

    }

  }

  return (

    <div className="space-y-6">

      <div className="flex items-center justify-between">

        <div>

          <h1 className="text-3xl font-bold">
            My Uploaded Reports
          </h1>

          <p className="text-slate-500">
            Reports uploaded by you.
          </p>

        </div>

        <button
          onClick={loadReports}
          className="rounded bg-slate-700 px-4 py-2 text-white"
        >
          Refresh
        </button>

      </div>

      <div className="overflow-x-auto rounded-xl bg-white shadow">

        <table className="min-w-full">

          <thead className="bg-slate-100">

            <tr>

              <th className="p-3">Report ID</th>

              <th className="p-3">Patient</th>

              <th className="p-3">Doctor</th>

              <th className="p-3">Test</th>

              <th className="p-3">Uploaded By</th>

              <th className="p-3">Uploaded At</th>

            </tr>

          </thead>

          <tbody>

            {reports.length === 0 ? (

              <tr>

                <td
                  colSpan="6"
                  className="p-6 text-center text-slate-500"
                >
                  No Reports Uploaded
                </td>

              </tr>

            ) : (

              reports.map((report) => (

                <tr
                  key={report.reportId}
                  className="border-b hover:bg-slate-50"
                >

                  <td className="p-3">
                    {report.reportId}
                  </td>

                  <td className="p-3">
                    {report.patientName}
                  </td>

                  <td className="p-3">
                    {report.doctorName}
                  </td>

                  <td className="p-3">
                    {report.testName}
                  </td>

                  <td className="p-3">
                    {report.uploadedBy}
                  </td>

                  <td className="p-3">
                    {report.uploadedAt}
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