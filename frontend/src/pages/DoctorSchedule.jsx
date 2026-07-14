import { useEffect, useState } from "react";
import { api } from "../api/client";

export default function DoctorSchedule() {

  const [schedule, setSchedule] = useState(null);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    loadSchedule();
  }, []);

  async function loadSchedule() {
    try {
      const res = await api.get("/api/doctor-schedules/my-schedule");
      setSchedule(res.data);
    } catch (err) {
      console.error(err);
      alert(err.response?.data || "Unable to load schedule");
    } finally {
      setLoading(false);
    }
  }

  if (loading) {
    return (
      <div className="p-6 text-lg">
        Loading Schedule...
      </div>
    );
  }

  if (!schedule) {
    return (
      <div className="rounded-lg bg-white p-6 shadow">
        <h2 className="text-xl font-bold">
          My Schedule
        </h2>

        <p className="mt-4 text-red-600">
          Schedule not found.
        </p>
      </div>
    );
  }

  return (
    <div className="space-y-6">

      <h1 className="text-3xl font-bold">
        My Schedule
      </h1>

      <div className="rounded-lg bg-white p-6 shadow">

        <div className="grid grid-cols-1 gap-4 md:grid-cols-2">

          <div>
            <p className="text-gray-500">
              Schedule ID
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.scheduleId}
            </h3>
          </div>

          <div>
            <p className="text-gray-500">
              Doctor ID
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.doctorId}
            </h3>
          </div>

          <div>
            <p className="text-gray-500">
              Working Days
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.workingDays}
            </h3>
          </div>

          <div>
            <p className="text-gray-500">
              Consultation Duration
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.consultationDuration} Minutes
            </h3>
          </div>

          <div>
            <p className="text-gray-500">
              Start Time
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.startTime}
            </h3>
          </div>

          <div>
            <p className="text-gray-500">
              End Time
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.endTime}
            </h3>
          </div>

          <div className="md:col-span-2">
            <p className="text-gray-500">
              Created At
            </p>

            <h3 className="text-lg font-semibold">
              {schedule.createdAt}
            </h3>
          </div>

        </div>

      </div>

    </div>
  );
}