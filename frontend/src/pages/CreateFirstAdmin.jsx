import { useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  FiEye,
  FiEyeOff,
  FiLock,
  FiMail,
  FiUser,
  FiUserPlus,
} from "react-icons/fi";

import { authApi } from "../api/services";
import logo from "../assests/logo.png";
import background from "../assests/background.jpeg";

export default function CreateFirstAdmin() {
  const navigate = useNavigate();

  const [form, setForm] = useState({
    name: "",
    email: "",
    phoneNumber: "",
    password: "",
  });

  const [showPassword, setShowPassword] = useState(false);
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");

  async function handleSubmit(e) {
    e.preventDefault();

    setLoading(true);
    setError("");

    try {
      await authApi.createFirstAdmin(form);

      alert("Super Admin Created Successfully.");

      navigate("/login");
    } catch (err) {
      setError(
        err?.response?.data ||
          err.message ||
          "Unable to create Super Admin."
      );
    } finally {
      setLoading(false);
    }
  }

  return (
    <main
      className="flex min-h-screen items-center justify-center bg-cover bg-center bg-no-repeat"
      style={{
        backgroundImage: `linear-gradient(rgba(0,0,0,0.30), rgba(0,0,0,0.30)), url(${background})`,
      }}
    >
      <section className="flex w-full items-center justify-center px-4">
        <form
          onSubmit={handleSubmit}
          className="w-full max-w-md rounded-2xl border border-gray-200 bg-white/95 p-8 shadow-2xl"
        >
          <div className="mb-6 flex justify-center">
            <img
              src={logo}
              alt="HealthNova"
              className="h-24 w-auto"
            />
          </div>

          <h2 className="text-center text-3xl font-bold text-slate-900">
            Create First Super Admin
          </h2>

          <p className="mt-2 mb-6 text-center text-slate-500">
            This page can be used only once.
          </p>

          {error && (
            <div className="mb-4 rounded-lg border border-red-200 bg-red-50 p-3 text-sm text-red-700">
              {error}
            </div>
          )}

          {/* Name */}
          <label className="block">
            <span className="mb-1 block text-sm font-semibold text-slate-700">
              Name
            </span>

            <div className="relative">
              <FiUser className="absolute left-3 top-3 text-slate-400" />

              <input
                className="form-field pl-10"
                type="text"
                required
                value={form.name}
                onChange={(e) =>
                  setForm({
                    ...form,
                    name: e.target.value,
                  })
                }
              />
            </div>
          </label>

          {/* Email */}
          <label className="mt-4 block">
            <span className="mb-1 block text-sm font-semibold text-slate-700">
              Email
            </span>

            <div className="relative">
              <FiMail className="absolute left-3 top-3 text-slate-400" />

              <input
                className="form-field pl-10"
                type="email"
                required
                value={form.email}
                onChange={(e) =>
                  setForm({
                    ...form,
                    email: e.target.value,
                  })
                }
              />
            </div>
          </label>

          {/* Phone Number */}
          <label className="mt-4 block">
            <span className="mb-1 block text-sm font-semibold text-slate-700">
              Phone Number
            </span>

            <div className="relative">
              <FiUser className="absolute left-3 top-3 text-slate-400" />

              <input
                className="form-field pl-10"
                type="text"
                required
                value={form.phoneNumber}
                onChange={(e) =>
                  setForm({
                    ...form,
                    phoneNumber: e.target.value,
                  })
                }
              />
            </div>
          </label>

          {/* Password */}
          <label className="mt-4 block">
            <span className="mb-1 block text-sm font-semibold text-slate-700">
              Password
            </span>

            <div className="relative">
              <FiLock className="absolute left-3 top-3 text-slate-400" />

              <input
                className="form-field pl-10 pr-10"
                type={showPassword ? "text" : "password"}
                required
                minLength={6}
                value={form.password}
                onChange={(e) =>
                  setForm({
                    ...form,
                    password: e.target.value,
                  })
                }
              />

              <button
                type="button"
                className="absolute right-3 top-1/2 -translate-y-1/2 text-slate-500 hover:text-slate-700"
                onClick={() => setShowPassword(!showPassword)}
              >
                {showPassword ? (
                  <FiEyeOff size={20} />
                ) : (
                  <FiEye size={20} />
                )}
              </button>
            </div>
          </label>

          <button
            type="submit"
            className="btn-primary mt-6 flex w-full items-center justify-center gap-2"
            disabled={loading}
          >
            <FiUserPlus />

            {loading
              ? "Creating..."
              : "Create Super Admin"}
          </button>
        </form>
      </section>
    </main>
  );
}