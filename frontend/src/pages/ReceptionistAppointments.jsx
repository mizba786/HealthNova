import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function ReceptionistAppointments() {

  const [appointments, setAppointments] = useState([]);
  const [departments, setDepartments] = useState([]);
  const [doctors, setDoctors] = useState([]);
  const [filteredDoctors, setFilteredDoctors] = useState([]);
  const [slots, setSlots] = useState([]);
  const [search, setSearch] = useState("");
  const [appointmentSearchType, setAppointmentSearchType] = useState("patient");
const [appointmentSearch, setAppointmentSearch] = useState("");
const [editingAppointment, setEditingAppointment] = useState(null);

  const [form, setForm] = useState({
    patientId: "",
    department: "",
    doctorId: "",
    appointmentDate: "",
    appointmentTime: "",
    reason: ""
  });

  useEffect(() => {
    loadAppointments();
    loadDepartments();
  }, []);

  useEffect(() => {
    if (search === "") {
      setFilteredDoctors(doctors);
    } else {
      setFilteredDoctors(
        doctors.filter((doctor) =>
          doctor.name.toLowerCase().includes(search.toLowerCase())
        )
      );
    }
  }, [search, doctors]);

  async function loadAppointments() {
    try {
      const res = await api.get("/api/appointments");
      setAppointments(res.data);
    } catch (err) {
      console.error(err);
    }
  }

  async function loadDepartments() {
    try {
      const res = await api.get("/api/appointments/departments");
      setDepartments(res.data);
    } catch (err) {
      console.error(err);
    }
  }

  async function loadDoctors(department) {
    try {
      const res = await api.get(
        `/api/appointments/doctors/${department}`
      );

      setDoctors(res.data);
      setFilteredDoctors(res.data);

    } catch (err) {
      console.error(err);
    }
  }

  async function loadSlots(
    doctorId,
    appointmentDate
  ) {

    if (!doctorId || !appointmentDate) return;

    try {

      const res = await api.get(
        `/api/appointments/slots/${doctorId}?appointmentDate=${appointmentDate}`
      );

      setSlots(res.data);

    } catch (err) {
      console.error(err);
    }
  }  function handleChange(e) {

    const { name, value } = e.target;

    setForm((prev) => ({
      ...prev,
      [name]: value
    }));

    if (name === "department") {

      setForm((prev) => ({
        ...prev,
        department: value,
        doctorId: "",
        appointmentTime: ""
      }));

      loadDoctors(value);
      setSlots([]);
    }

    if (name === "doctorId") {

      loadSlots(
        value,
        form.appointmentDate
      );
    }

    if (name === "appointmentDate") {

      loadSlots(
        form.doctorId,
        value
      );
    }
  }

  async function bookAppointment(e) {

    e.preventDefault();

    try {

      await api.post(
        "/api/appointments/book",
        form
      );

      alert("Appointment Booked Successfully");

      setForm({
        patientId: "",
        department: "",
        doctorId: "",
        appointmentDate: "",
        appointmentTime: "",
        reason: ""
      });

      setDoctors([]);
      setFilteredDoctors([]);
      setSlots([]);

      loadAppointments();

    } catch (err) {

      console.error(err);

      alert(
        err.response?.data ||
        "Unable to Book Appointment"
      );
    }
  }

  async function updateAppointment(e) {

  e.preventDefault();

  try {

    await api.put(
      `/api/appointments/${editingAppointment.appointmentId}`,
      form
    );

    alert("Appointment Updated Successfully");

    setEditingAppointment(null);

    loadAppointments();

  } catch (err) {

    alert(
      err.response?.data ||
      "Unable to Update Appointment"
    );

  }

}
  async function cancelAppointment(appointmentId) {

    if (!window.confirm("Cancel this appointment?"))
      return;

    try {

      await api.put(
        `/api/appointments/cancel/${appointmentId}`
      );

      alert("Appointment Cancelled");

      loadAppointments();

    } catch (err) {

      console.error(err);

      alert("Unable to Cancel");
    }
  }  return (
    <div className="space-y-8">

      <div>
        <h1 className="text-3xl font-bold text-slate-800">
          Appointment Management
        </h1>
        <p className="text-slate-500 mt-1">
          Book appointments and manage patients efficiently.
        </p>
      </div>

      <div className="grid grid-cols-1 xl:grid-cols-2 gap-6">

        {/* ================= BOOK APPOINTMENT ================= */}

        <div className="rounded-2xl bg-white shadow-lg border border-slate-200 p-6">

          <h2 className="text-xl font-bold text-slate-800 mb-6">
            📋 Book Appointment
          </h2>

          <form
  onSubmit={
    editingAppointment
      ? updateAppointment
      : bookAppointment
  }
  className="space-y-4"
>

            <div>
              <label className="block mb-2 font-semibold">
                Patient ID
              </label>

              <input
                name="patientId"
                value={form.patientId}
                onChange={handleChange}
                placeholder="Enter Patient ID"
                className="w-full rounded-lg border border-slate-300 p-3 focus:border-blue-500 focus:outline-none"
                required
              />
            </div>

            <div>
              <label className="block mb-2 font-semibold">
                Department
              </label>

              <select
                name="department"
                value={form.department}
                onChange={handleChange}
                className="w-full rounded-lg border border-slate-300 p-3"
                required
              >
                <option value="">
                  Select Department
                </option>

                {departments.map((department) => (

                  <option
                    key={department.departmentId}
                    value={department.departmentName}
                  >
                    {department.departmentName}
                  </option>

                ))}

              </select>
            </div>

            <div>
              <label className="block mb-2 font-semibold">
                Doctor
              </label>

              <select
                name="doctorId"
                value={form.doctorId}
                onChange={handleChange}
                className="w-full rounded-lg border border-slate-300 p-3"
                required
              >
                <option value="">
                  Select Doctor
                </option>

                {filteredDoctors.map((doctor) => (

                  <option
                    key={doctor.doctorId}
                    value={doctor.doctorId}
                  >
                    {doctor.name}
                  </option>

                ))}

              </select>
            </div>

            <div className="grid grid-cols-2 gap-4">

              <div>
                <label className="block mb-2 font-semibold">
                  Appointment Date
                </label>

                <input
                  type="date"
                  name="appointmentDate"
                  value={form.appointmentDate}
                  onChange={handleChange}
                  className="w-full rounded-lg border border-slate-300 p-3"
                  required
                />
              </div>

              <div>
                <label className="block mb-2 font-semibold">
                  Time Slot
                </label>

                <select
                  name="appointmentTime"
                  value={form.appointmentTime}
                  onChange={handleChange}
                  className="w-full rounded-lg border border-slate-300 p-3"
                  required
                >
                  <option value="">
                    Select Slot
                  </option>

                  {slots.map((slot) => (

                    <option
                      key={slot}
                      value={slot}
                    >
                      {slot}
                    </option>

                  ))}

                </select>
              </div>

            </div>

            <div>

              <label className="block mb-2 font-semibold">
                Reason
              </label>

              <textarea
                name="reason"
                value={form.reason}
                onChange={handleChange}
                rows="3"
                placeholder="Reason for appointment"
                className="w-full rounded-lg border border-slate-300 p-3"
                required
              />

            </div>

            <button
              type="submit"
              className="w-full rounded-lg bg-blue-600 py-3 font-semibold text-white hover:bg-blue-700"
            >
            {editingAppointment
? "Update Appointment"
: "Book Appointment"}
            </button>

          </form>

        </div>
        {/* ================= AVAILABLE DOCTORS ================= */}

        <div className="rounded-2xl bg-white shadow-lg border border-slate-200 p-6">

          <div className="flex items-center justify-between mb-5">

            <h2 className="text-xl font-bold text-slate-800">
              👨‍⚕️ Available Doctors
            </h2>

            <input
              type="text"
              placeholder="🔍 Search Doctor..."
              value={search}
              onChange={(e) => setSearch(e.target.value)}
              className="rounded-lg border border-slate-300 px-4 py-2 focus:outline-none focus:border-blue-500"
            />

          </div>

          <div className="overflow-x-auto">

            <table className="min-w-full border-collapse">

              <thead>

                <tr className="bg-blue-50">

                  <th className="border p-3 text-left">Doctor ID</th>

                  <th className="border p-3 text-left">Doctor Name</th>

                  <th className="border p-3 text-left">Department</th>

                  <th className="border p-3 text-left">Experience</th>

                  <th className="border p-3 text-left">Fee</th>

                  <th className="border p-3 text-center">Status</th>

                </tr>

              </thead>

              <tbody>

                {filteredDoctors.length === 0 ? (

                  <tr>

                    <td
                      colSpan="6"
                      className="border p-5 text-center text-slate-500"
                    >
                      No doctors found
                    </td>

                  </tr>

                ) : (

                  filteredDoctors.map((doctor) => (

                    <tr
                      key={doctor.doctorId}
                      onClick={() =>
                        setForm((prev) => ({
                          ...prev,
                          doctorId: doctor.doctorId
                        }))
                      }
                      className="cursor-pointer hover:bg-blue-50 transition"
                    >

                      <td className="border p-3">
                        {doctor.doctorId}
                      </td>

                      <td className="border p-3 font-semibold">
                        {doctor.name}
                      </td>

                      <td className="border p-3">
                        {doctor.department}
                      </td>

                      <td className="border p-3">
                        {doctor.experience} Years
                      </td>

                      <td className="border p-3">
                        ₹{doctor.consultationFee}
                      </td>

                      <td className="border p-3 text-center">

                        <span className="rounded-full bg-green-100 px-3 py-1 text-sm font-semibold text-green-700">

                          {doctor.availability}

                        </span>

                      </td>

                    </tr>

                  ))

                )}

              </tbody>

            </table>

          </div>

        </div>

      </div>
   {/* ================= APPOINTMENT HISTORY ================= */}

<div className="rounded-2xl bg-white shadow-lg border border-slate-200">

  <div className="border-b border-slate-200 p-5">

    <div className="flex flex-col md:flex-row md:items-center md:justify-between gap-4">

      <h2 className="text-2xl font-bold text-slate-800">
        📅 Appointment History
      </h2>

      <div className="flex gap-3">

        <select
          value={appointmentSearchType}
          onChange={(e) => setAppointmentSearchType(e.target.value)}
          className="rounded-lg border border-slate-300 px-4 py-2"
        >
          <option value="patient">Patient</option>
          <option value="appointment">Appointment ID</option>
          <option value="doctor">Doctor</option>
        </select>

        <input
          type="text"
          value={appointmentSearch}
          onChange={(e) => setAppointmentSearch(e.target.value)}
          placeholder="Search..."
          className="rounded-lg border border-slate-300 px-4 py-2 w-72"
        />

      </div>

    </div>

  </div>

  <div className="overflow-x-auto">

    <table className="min-w-full">

      <thead className="bg-slate-100">

        <tr>

          <th className="p-4 text-left">Appointment ID</th>
          <th className="p-4 text-left">Patient</th>
          <th className="p-4 text-left">Doctor</th>
          <th className="p-4 text-left">Date</th>
          <th className="p-4 text-left">Time</th>
          <th className="p-4 text-left">Status</th>
          <th className="p-4 text-center">Action</th>

        </tr>

      </thead>

      <tbody>

        {appointments.length === 0 ? (

          <tr>

            <td
              colSpan="7"
              className="p-6 text-center text-slate-500"
            >
              No Appointments Found
            </td>

          </tr>

        ) : (
appointments
  .filter((appointment) => {

    if (!appointmentSearch.trim()) {
      return true;
    }

    if (appointmentSearchType === "patient") {
      return appointment.patientName
        .toLowerCase()
        .includes(appointmentSearch.toLowerCase());
    }

    if (appointmentSearchType === "appointment") {
      return appointment.appointmentId
        .toLowerCase()
        .includes(appointmentSearch.toLowerCase());
    }

    return appointment.doctorName
      .toLowerCase()
      .includes(appointmentSearch.toLowerCase());

  })
  .map((appointment) => (
       

            <tr
              key={appointment.appointmentId}
              className="border-b hover:bg-slate-50"
            >

              <td className="p-4 font-semibold">
                {appointment.appointmentId}
              </td>

              <td className="p-4">
                {appointment.patientName}
              </td>

              <td className="p-4">
                {appointment.doctorName}
              </td>

              <td className="p-4">
                {appointment.appointmentDate}
              </td>

              <td className="p-4">
                {appointment.appointmentTime}
              </td>

              <td className="p-4">

                <span
                  className={`rounded-full px-3 py-1 text-sm font-semibold ${
                    appointment.status === "BOOKED"
                      ? "bg-blue-100 text-blue-700"
                      : appointment.status === "COMPLETED"
                      ? "bg-green-100 text-green-700"
                      : "bg-red-100 text-red-700"
                  }`}
                >
                  {appointment.status}
                </span>

              </td>

              <td className="p-4 text-center">

                {appointment.status === "BOOKED" && (

<div className="flex gap-2 justify-center">

  <button
  onClick={async () => {

  setEditingAppointment(appointment);

  if (appointment.department) {
    await loadDoctors(appointment.department);
  }

  if (appointment.doctorId && appointment.appointmentDate) {
    await loadSlots(
      appointment.doctorId,
      appointment.appointmentDate
    );
  }

  setForm({
    patientId: appointment.patientId || "",
    department: appointment.department || "",
    doctorId: appointment.doctorId || "",
    appointmentDate: appointment.appointmentDate || "",
    appointmentTime: appointment.appointmentTime || "",
    reason: appointment.reason || ""
  });

}}
    className="rounded-lg bg-blue-600 px-4 py-2 text-white hover:bg-blue-700"
  >
    Edit
  </button>

  <button
    onClick={() =>
      cancelAppointment(
        appointment.appointmentId
      )
    }
    className="rounded-lg bg-red-600 px-4 py-2 text-white hover:bg-red-700"
  >
    Cancel
  </button>

</div>

                )}

              </td>

            </tr>

          ))

        )}

      </tbody>

    </table>

  </div>

</div>

    </div>

  );

}