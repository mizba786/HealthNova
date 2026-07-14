import { labelFor } from "../config/fields";

export default function DataTable({ rows = [], columns = [], empty = "No records found", actions }) {
  if (!rows.length) {
    return <div className="rounded-lg border border-dashed border-slate-300 bg-white p-8 text-center text-sm text-slate-500">{empty}</div>;
  }

  const visibleColumns = columns.length ? columns : Object.keys(rows[0]).slice(0, 7);

  return (
    <div className="overflow-hidden rounded-lg border border-slate-200 bg-white">
      <div className="overflow-x-auto">
        <table className="min-w-full divide-y divide-slate-200 text-sm">
          <thead className="bg-slate-50">
            <tr>
              {visibleColumns.map((column) => (
                <th key={column} className="px-4 py-3 text-left text-xs font-semibold uppercase text-slate-500">
                  {labelFor(column)}
                </th>
              ))}
              {actions ? <th className="px-4 py-3 text-right text-xs font-semibold uppercase text-slate-500">Actions</th> : null}
            </tr>
          </thead>
          <tbody className="divide-y divide-slate-100">
            {rows.map((row, index) => (
              <tr key={row.id || row.patientId || row.appointmentId || row.doctorId || row.billId || index} className="hover:bg-brand-50/40">
                {visibleColumns.map((column) => (
                  <td key={column} className="whitespace-nowrap px-4 py-3 text-slate-700">
                    {typeof row[column] === "boolean" ? (row[column] ? "Active" : "Inactive") : row[column] ?? "-"}
                  </td>
                ))}
                {actions ? <td className="px-4 py-3 text-right">{actions(row)}</td> : null}
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  );
}
