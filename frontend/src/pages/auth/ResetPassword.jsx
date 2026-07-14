import { useState } from "react";
import { Link, useNavigate, useSearchParams } from "react-router-dom";
import { apiError } from "../../api/client";
import { authApi } from "../../api/services";

export default function ResetPassword() {
  const [params] = useSearchParams();
  const [form, setForm] = useState({ email: params.get("email") || "", newPassword: "" });
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function submit(event) {
    event.preventDefault();
    setError("");
    try {
      await authApi.resetPassword(form);
      navigate("/login", { replace: true });
    } catch (err) {
      setError(apiError(err));
    }
  }

  return (
    <main className="grid min-h-screen place-items-center bg-slate-50 px-4">
      <form onSubmit={submit} className="w-full max-w-md rounded-lg border border-slate-200 bg-white p-8 shadow-soft">
        <h1 className="text-2xl font-bold text-slate-950">Reset password</h1>
        {error ? <p className="mt-4 rounded-lg bg-red-50 p-3 text-sm font-semibold text-red-700">{error}</p> : null}
        <label className="mt-6 block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">Email</span>
          <input className="form-field" type="email" required value={form.email} onChange={(e) => setForm({ ...form, email: e.target.value })} />
        </label>
        <label className="mt-4 block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">New password</span>
          <input className="form-field" type="password" required minLength={6} value={form.newPassword} onChange={(e) => setForm({ ...form, newPassword: e.target.value })} />
        </label>
        <button className="btn-primary mt-6 w-full">Reset password</button>
        <Link className="mt-5 block text-center text-sm font-semibold text-brand-700" to="/login">Back to login</Link>
      </form>
    </main>
  );
}
