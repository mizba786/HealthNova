import { useEffect, useState } from "react";
import { FiRefreshCw, FiSave, FiSearch } from "react-icons/fi";
import { apiError } from "../api/client";
import { resourceApi } from "../api/services";
import Loading from "../components/Loading";

export default function DoctorSchedule() {

  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [notice, setNotice] = useState("");

  const [doctors, setDoctors] = useState([]);
  const [filteredDoctors, setFilteredDoctors] = useState([]);
  const [selectedDoctor, setSelectedDoctor] = useState(null);

  const [search, setSearch] = useState("");

  const [schedules, setSchedules] = useState([]);

  const [form, setForm] = useState({
    doctorId: "",
    workingDays: "",
    startTime: "",
    endTime: "",
    consultationDuration: 20
  });

  async function load() {

    setLoading(true);
    setError("");

    try {

    const doctorData =
  await resourceApi.list("doctors");

const scheduleData =
  await resourceApi.list("doctorSchedules");

      setDoctors(doctorData);
      setSchedules(scheduleData);

      setFilteredDoctors([]);

    } catch (err) {

      setError(apiError(err));

    } finally {

      setLoading(false);

    }

  }

  useEffect(() => {

    load();

  }, []);

  function handleSearch(value) {

    setSearch(value);

    if (!value.trim()) {

      setFilteredDoctors([]);
      return;

    }

    const keyword = value.toLowerCase();

    const results = doctors.filter((doctor) =>
      doctor.doctorId.toLowerCase().includes(keyword) ||
      doctor.name.toLowerCase().includes(keyword)
    );

    setFilteredDoctors(results);

  }

  function selectDoctor(doctor) {

    setSelectedDoctor(doctor);

    setSearch(
      `${doctor.doctorId} - ${doctor.name}`
    );

    setFilteredDoctors([]);

    setForm((current) => ({
      ...current,
      doctorId: doctor.doctorId
    }));

  }

  async function saveSchedule() {

    setError("");
    setNotice("");

    if (!form.doctorId) {
      setError("Please select a doctor.");
      return;
    }

    if (!form.workingDays) {
      setError("Please select working days.");
      return;
    }

    if (!form.startTime || !form.endTime) {
      setError("Please select start time and end time.");
      return;
    }

    try {

      await resourceApi.create(
        "doctorSchedules",
        form
      );

      setNotice(
        "Doctor schedule created successfully."
      );

      setForm({
        doctorId: "",
        workingDays: "",
        startTime: "",
        endTime: "",
        consultationDuration: 20
      });

      setSearch("");
      setSelectedDoctor(null);

      await load();

    } catch (err) {

      setError(apiError(err));

    }

  }

  function doctorName(doctorId) {

    const doctor = doctors.find(
      (d) => d.doctorId === doctorId
    );

    return doctor ? doctor.name : "-";

  }
  return (

<section className="space-y-6">

  <div className="flex items-center justify-between">

    <div>

      <h1 className="text-2xl font-bold text-slate-900">
        Doctor Schedule
      </h1>

      <p className="text-sm text-slate-500">
        Assign and manage doctor schedules.
      </p>

    </div>

    <button
      className="btn-secondary"
      onClick={load}
    >
      <FiRefreshCw />
      Refresh
    </button>

  </div>

  {error && (

    <div className="rounded-lg bg-red-100 p-4 text-red-700">
      {error}
    </div>

  )}

  {notice && (

    <div className="rounded-lg bg-green-100 p-4 text-green-700">
      {notice}
    </div>

  )}

  <div className="rounded-xl border border-slate-200 bg-white p-6 shadow-sm">

    <div className="relative">

      <label className="mb-2 block font-semibold">
        Search Doctor
      </label>

      <div className="relative">

        <FiSearch className="absolute left-3 top-3 text-slate-400" />

        <input
          className="form-field pl-10"
          placeholder="Search Doctor ID or Name..."
          value={search}
          onChange={(e) =>
            handleSearch(e.target.value)
          }
        />

      </div>

      {filteredDoctors.length > 0 && (

        <div className="absolute z-20 mt-1 max-h-60 w-full overflow-auto rounded-lg border bg-white shadow-lg">

          {filteredDoctors.map((doctor) => (

            <button
              key={doctor.doctorId}
              type="button"
              onClick={() =>
                selectDoctor(doctor)
              }
              className="block w-full border-b px-4 py-3 text-left hover:bg-slate-100"
            >

              <strong>

                {doctor.doctorId}

              </strong>

              {" - "}

              {doctor.name}

            </button>

          ))}

        </div>

      )}

    </div>

    {selectedDoctor && (

      <div className="mt-4 rounded-lg bg-blue-50 p-4">

        <h3 className="font-semibold text-blue-900">

          Selected Doctor

        </h3>

        <p className="mt-1">

          <strong>ID:</strong> {selectedDoctor.doctorId}

        </p>

        <p>

          <strong>Name:</strong> {selectedDoctor.name}

        </p>

        <p>

          <strong>Department:</strong> {selectedDoctor.department}

        </p>

      </div>

    )}

    <div className="mt-6 grid gap-6 lg:grid-cols-2">

      <div>

        <label className="mb-3 block font-semibold">
          Working Days
        </label>

        <div className="grid grid-cols-2 gap-3">

          {[
            "Monday",
            "Tuesday",
            "Wednesday",
            "Thursday",
            "Friday",
            "Saturday",
            "Sunday"
          ].map((day) => (

            <label
              key={day}
              className="flex items-center gap-2 rounded-lg border p-3"
            >

              <input
                type="checkbox"
                checked={
                  form.workingDays
                    .split(",")
                    .filter(Boolean)
                    .includes(day)
                }
                onChange={(e) => {

                  const days =
                    form.workingDays
                      ? form.workingDays
                          .split(",")
                          .filter(Boolean)
                      : [];

                  if (e.target.checked) {

                    days.push(day);

                  } else {

                    const index =
                      days.indexOf(day);

                    if (index !== -1) {

                      days.splice(index, 1);

                    }

                  }

                  setForm({

                    ...form,

                    workingDays:
                      days.join(",")

                  });

                }}
              />

              {day}

            </label>

          ))}

        </div>

      </div>

      <div>

        <label className="mb-2 block font-semibold">
          Start Time
        </label>

        <input
          type="time"
          className="form-field"
          value={form.startTime}
          onChange={(e) =>
            setForm({
              ...form,
              startTime: e.target.value
            })
          }
        />

        <label className="mb-2 mt-5 block font-semibold">
          End Time
        </label>

        <input
          type="time"
          className="form-field"
          value={form.endTime}
          onChange={(e) =>
            setForm({
              ...form,
              endTime: e.target.value
            })
          }
        />

        <label className="mb-2 mt-5 block font-semibold">
          Consultation Duration (Minutes)
        </label>

        <input
          type="number"
          min="5"
          className="form-field"
          value={form.consultationDuration}
          onChange={(e) =>
            setForm({
              ...form,
              consultationDuration:
                e.target.value
            })
          }
        />

<div className="mt-8 flex justify-start">
  <button
    className="btn-primary px-8"
    type="button"
    onClick={saveSchedule}
  >
    <FiSave />
    Save Schedule
  </button>
</div>

      </div>
      

    </div>

  </div>
  <hr className="my-8" />

<h2 className="mb-4 text-xl font-bold text-slate-900">
  Doctor Schedule List
</h2>

{loading ? (

  <Loading label="Loading schedules..." />

) : (

  <div className="overflow-x-auto rounded-xl border border-slate-200">

    <table className="min-w-full">

      <thead className="bg-slate-100">

        <tr>

          <th className="px-4 py-3 text-left font-semibold">
            Schedule ID
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Doctor ID
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Doctor Name
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Department
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Working Days
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Time
          </th>

          <th className="px-4 py-3 text-left font-semibold">
            Duration
          </th>

        </tr>

      </thead>

      <tbody>

        {schedules.length === 0 ? (

          <tr>

            <td
              colSpan="7"
              className="py-10 text-center text-slate-500"
            >

              No schedules found.

            </td>

          </tr>

        ) : (

          schedules.map((schedule) => {

            const doctor =
              doctors.find(
                (d) =>
                  d.doctorId ===
                  schedule.doctorId
              );

            return (

              <tr
                key={schedule.scheduleId}
                className="border-t hover:bg-slate-50"
              >

                <td className="px-4 py-3">

                  {schedule.scheduleId}

                </td>

                <td className="px-4 py-3">

                  {schedule.doctorId}

                </td>

                <td className="px-4 py-3">

                  {doctor?.name || "-"}

                </td>

                <td className="px-4 py-3">

                  {doctor?.department || "-"}

                </td>

                <td className="px-4 py-3">

                  {schedule.workingDays}

                </td>

                <td className="px-4 py-3">

                  {schedule.startTime}
                  {" - "}
                  {schedule.endTime}

                </td>

                <td className="px-4 py-3">

                  {schedule.consultationDuration} mins

                </td>

              </tr>

            );

          })

        )}

      </tbody>

    </table>

  </div>

)}

</section>

);

}