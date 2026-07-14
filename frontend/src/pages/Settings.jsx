import { useState } from "react";
import { apiError } from "../api/client";
import { authApi } from "../api/services";
import { useAuth } from "../context/AuthContext";

export default function Settings() {
  const { user } = useAuth();
  const [form, setForm] = useState({ email: user?.email || "", oldPassword: "", newPassword: "" });
  const [error, setError] = useState("");
  const [notice, setNotice] = useState("");

  async function submit(event) {
    event.preventDefault();
    setError("");
    setNotice("");
    try {
      const result = await authApi.changePassword(form);
      setNotice(typeof result === "string" ? result : "Password changed successfully.");
      setForm({ email: form.email, oldPassword: "", newPassword: "" });
    } catch (err) {
      setError(apiError(err));
    }
  }

  return (
    <section className="space-y-6">
      <div>
        <h1 className="text-2xl font-bold text-slate-950">Settings</h1>
        <p className="mt-1 text-sm text-slate-500">Security settings connected to `/api/auth/change-password`.</p>
      </div>
      <form onSubmit={submit} className="max-w-xl rounded-lg border border-slate-200 bg-white p-6 shadow-sm">
        {notice ? <p className="mb-4 rounded-lg bg-green-50 p-3 text-sm font-semibold text-green-700">{notice}</p> : null}
        {error ? <p className="mb-4 rounded-lg bg-red-50 p-3 text-sm font-semibold text-red-700">{error}</p> : null}
        <label className="block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">Email</span>
          <input className="form-field" type="email" required value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
        </label>
        <label className="mt-4 block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">Old password</span>
          <input className="form-field" type="password" required value={form.oldPassword} onChange={(e) => setForm({ ...form, oldPassword: e.target.value })} />
        </label>
        <label className="mt-4 block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">New password</span>
          <input className="form-field" type="password" minLength={6} required value={form.newPassword} onChange={(e) => setForm({ ...form, newPassword: e.target.value })} />
        </label>
        <button className="btn-primary mt-6">Update password</button>
      </form>
    </section>
  );
}
