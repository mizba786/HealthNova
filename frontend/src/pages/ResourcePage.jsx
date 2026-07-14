import { useEffect, useMemo, useState } from "react";
import { FiX } from "react-icons/fi";
import {
  FiCheckCircle,
  FiEdit,
  FiEye,
  FiRefreshCw,
  FiSearch,
  FiXCircle
} from "react-icons/fi";
import { apiError } from "../api/client";
import { endpoints, resourceApi } from "../api/services";
import DataTable from "../components/DataTable";
import Loading from "../components/Loading";
import ResourceForm from "../components/ResourceForm";
import {
  fieldSets,
  tableColumns,
  labelFor
} from "../config/fields";
import { useAuth } from "../context/AuthContext";

export default function ResourcePage({ resourceKey, title, description, allowCreate = true }) {
  const [rows, setRows] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [notice, setNotice] = useState("");
  const [searchType, setSearchType] = useState("name");
const [searchValue, setSearchValue] = useState("");
const [allRows, setAllRows] = useState([]);
const [editing, setEditing] = useState(null);
const [viewing, setViewing] = useState(null);
  const endpoint = endpoints[resourceKey];
  const { user, role } = useAuth();
  const fields = fieldSets[resourceKey] || [];

  const idField = useMemo(() => {
    const candidates = ["patientId", "appointmentId", "doctorId", "technicianId", "pharmacistId", "staffId", "medicineId", "labTestId", "departmentId", "requestId", "reportId", "noteId", "prescriptionId", "billId", "id"];
    return candidates.find((key) => rows.some((row) => row[key])) || "id";
  }, [rows]);

  async function load() {
  setLoading(true);
  setError("");

  try {
    let data;

    if (
      role === "DOCTOR" &&
      (resourceKey === "appointments" || resourceKey === "patients")
    ) {
      data = await resourceApi.list(resourceKey, user?.name);
    } else {
      data = await resourceApi.list(resourceKey);
    }

   const result = Array.isArray(data)
  ? data
  : data
  ? [data]
  : [];

setRows(result);
setAllRows(result);
  } catch (err) {
    setError(apiError(err));
  } finally {
    setLoading(false);
  }
}

  useEffect(() => {
    load();
  }, [resourceKey]);
async function searchPatient() {

  if (!searchValue.trim()) {
    load();
    return;
  }

  try {

    let url;

    if (searchType === "id") {
      url = endpoints.patients.searchById(searchValue);
    } else {
      url = endpoints.patients.searchByName(searchValue);
    }

    const data = await resourceApi.get(url);

    setRows(Array.isArray(data) ? data : [data]);

  } catch (err) {

    setRows([]);
    setError(apiError(err));

  }

}
async function create(values) {

  setError("");
  setNotice("");

  try {

    if (editing) {

     await resourceApi.update(
    resourceKey,
    editing[idField],
    values
);

     setNotice(`${endpoint.label} updated successfully.`);

      setEditing(null);

    } else {

      await resourceApi.create(
        resourceKey,
        values
      );

      setNotice(`${endpoint.label} saved successfully.`);
    }

    await load();
    setEditing(null);

  } catch (err) {

    setError(apiError(err));

  }

}
  async function action(pathFactory, payload, success) {
    setError("");
    setNotice("");
    try {
      await resourceApi.put(pathFactory, payload);
      setNotice(success);
      await load();
    } catch (err) {
      setError(apiError(err));
    }
  }

  return (
    <section className="space-y-6">
      <div className="flex flex-col gap-4">

  <div className="flex items-center justify-between">

    <div>
      <h1 className="text-2xl font-bold text-slate-950">
        {title || endpoint.label}
      </h1>

      <p className="mt-1 text-sm text-slate-500">
        {description}
      </p>
    </div>

    <button className="btn-secondary" onClick={load}>
      <FiRefreshCw />
      Refresh
    </button>

  </div>

  

</div>
      {error ? <div className="rounded-lg border border-red-200 bg-red-50 p-4 text-sm font-semibold text-red-700">{error}</div> : null}
      {notice ? <div className="rounded-lg border border-green-200 bg-green-50 p-4 text-sm font-semibold text-green-700">{notice}</div> : null}
    {allowCreate && endpoint.create && fields.length ? (
  <>
    <ResourceForm
      fields={fields}
      onSubmit={create}
      initial={editing || {}}
      submitLabel={
        editing
          ? "Update"
          : `Create ${endpoint.label}`
      }
    />

    {[
  "patients",
  "doctors",
  "receptionists",
  "labTechnicians",
  "pharmacists",
  "billingStaff",
  "medicines",
  "labTestMasters",
  "departments",
].includes(resourceKey) && (

<div className="flex items-center gap-4 mb-4 flex-wrap">

<input
type="text"
className="form-field"
style={{ width: "350px" }}
placeholder={`Search ${endpoint.label}`}
value={searchValue}
onChange={(e)=>{

const value=e.target.value;

setSearchValue(value);

if(!value.trim()){

setRows(allRows);

return;

}

const keyword=value.toLowerCase();

const filtered=allRows.filter((row)=>

Object.values(row).some((item)=>

String(item)

.toLowerCase()

.includes(keyword)

)

);

setRows(filtered);

}}
/>

<button
className="btn-primary"
onClick={()=>{

setSearchValue("");

setRows(allRows);

}}
>

Reset

</button>

</div>

)}
  </>
) : null}
      {loading ? <Loading label={`Loading ${endpoint.label.toLowerCase()}`} /> : (
        <DataTable
          rows={rows}
          columns={tableColumns[resourceKey]}
          actions={(row) => (
          <div className="flex justify-end gap-2">

  {resourceKey === "patients" && (
  <>
    <button
  className="btn-secondary px-3 py-1"
  onClick={() => {
    setEditing(row);
  }}
>
  Edit
</button>

    <button
      className="btn-secondary px-3 py-1 bg-red-600 text-white"
      onClick={async () => {
        if (!window.confirm("Delete this patient?")) return;

        try {
          await resourceApi.remove(
            "patients",
            row.patientId
          );

          await load();

          setNotice("Patient deleted successfully.");

        } catch (err) {
          setError(apiError(err));
        }
      }}
    >
      Delete
    </button>
  </>
)}

 
{endpoint.status && (

<div className="flex items-center gap-2">

<button
className="btn-secondary p-2"
title="Edit"
onClick={() => setEditing(row)}
>
<FiEdit />
</button>

<button
className="btn-secondary p-2"
title="View"
onClick={() => setViewing(row)}
>
<FiEye />
</button>

<button
className="btn-secondary p-2"
title={
  (row.active !== undefined
    ? row.active
    : row.status === "ACTIVE")
    ? "Disable"
    : "Enable"
}
onClick={() =>
  action(
    endpoint.status(row[idField]),
    {
      active: row.active !== undefined
        ? !row.active
        : row.status !== "ACTIVE",
    },
    "Status updated"
  )
}
>
  {(row.active !== undefined
    ? row.active
    : row.status === "ACTIVE")
    ? <FiXCircle />
    : <FiCheckCircle />}
</button>

</div>

)}
  {endpoint.cancel && row.status !== "CANCELLED" ? (
    <button
      className="btn-secondary px-3 py-1"
      onClick={() =>
        action(
          endpoint.cancel(row[idField]),
          {},
          "Appointment cancelled"
        )
      }
    >
      Cancel
    </button>
  ) : null}

  {endpoint.complete && row.status !== "COMPLETED" ? (
    <button
      className="btn-secondary px-3 py-1"
      onClick={() =>
        action(
          endpoint.complete(row[idField]),
          {},
          "Appointment completed"
        )
      }
    >
      Complete
    </button>
  ) : null}

</div>
          )}
        />
      )}
      {viewing && (

<div className="fixed inset-0 z-50 flex items-center justify-center bg-black/50">

  <div className="w-full max-w-2xl max-h-[90vh] overflow-y-auto rounded-xl bg-white p-6 shadow-xl relative">

   <div className="sticky top-0 z-10 mb-4 flex items-center justify-between bg-white pb-3">

      <h2 className="text-xl font-bold">
        Details
      </h2>

     <button
  className="absolute right-4 top-4 rounded-full p-2 hover:bg-slate-100"
  onClick={() => setViewing(null)}
>
  <FiX size={22} />
</button>

    </div>

    <div className="grid grid-cols-2 gap-4">

      {Object.entries(viewing).map(([key, value]) => (

        <div
          key={key}
          className="rounded-lg border p-3"
        >

          <p className="text-xs text-slate-500">

            {labelFor(key)}

          </p>

          <p className="font-semibold">

            {String(value)}

          </p>

        </div>

      ))}

    </div>

  </div>

</div>

)}
    </section>
  );
}