import { useEffect, useState } from "react";
import { FiActivity, FiCalendar, FiDollarSign, FiUsers } from "react-icons/fi";
import { apiError } from "../api/client";
import { resourceApi } from "../api/services";
import { useAuth } from "../context/AuthContext";
import Loading from "../components/Loading";
import StatCard from "../components/StatCard";
import { labelFor } from "../config/fields";

const icons = [FiUsers, FiCalendar, FiDollarSign, FiActivity];

export default function Dashboard({ title, endpointKey, subtitle }) {

  const { user, role } = useAuth();

  const [data, setData] = useState(null);
  const [error, setError] = useState("");

  useEffect(() => {

    let active = true;

    async function loadDashboard() {

      try {

        let result;

        if (endpointKey === "doctorDashboard") {

          console.log("Logged in user:", user);
          console.log("Doctor name:", user?.name);

          result = await resourceApi.list(
            "doctorDashboard",
            user?.name
          );

        } else {

          result = await resourceApi.list(endpointKey);

        }

        if (active) {
          setData(result);
        }

      } catch (err) {

        if (active) {
          setError(apiError(err));
        }

      }

    }

    if (role !== "DOCTOR" || user?.name) {
      loadDashboard();
    }

    return () => {
      active = false;
    };

  }, [endpointKey, role, user?.name]);

  const metrics =
    data &&
    typeof data === "object" &&
    !Array.isArray(data)
      ? Object.entries(data).filter(
          ([, value]) => typeof value === "number"
        )
      : [];

  return (

    <section className="space-y-6">

      <div>

        <h1 className="text-2xl font-bold text-slate-950">
          {title}
        </h1>

        <p className="mt-1 text-sm text-slate-500">
          {subtitle}
        </p>

      </div>

      {error && (

        <div className="rounded-lg border border-red-200 bg-red-50 p-4 text-sm font-semibold text-red-700">
          {error}
        </div>

      )}

      {!data && !error && (
        <Loading label="Loading dashboard" />
      )}

      {metrics.length > 0 && (

        <div className="grid gap-4 sm:grid-cols-2 xl:grid-cols-4">

          {metrics.map(([key, value], index) => (

            <StatCard
              key={key}
              label={labelFor(key)}
              value={value}
              icon={icons[index % icons.length]}
            />

          ))}

        </div>

      )}

    </section>

  );

}