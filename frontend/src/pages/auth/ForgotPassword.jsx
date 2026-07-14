import { useState } from "react";
import { Link, useNavigate } from "react-router-dom";
import { authApi } from "../../api/services";
import { apiError } from "../../api/client";

export default function ForgotPassword() {
  const [email, setEmail] = useState("");
  const [message, setMessage] = useState("");
  const [error, setError] = useState("");
  const navigate = useNavigate();

  async function submit(event) {
    event.preventDefault();
    setError("");
    try {
      const result = await authApi.forgotPassword({ email });
      setMessage(typeof result === "string" ? result : "OTP sent to your email.");
      setTimeout(() => navigate(`/otp-verification?email=${encodeURIComponent(email)}`), 600);
    } catch (err) {
      setError(apiError(err));
    }
  }

  return <AuthPanel title="Forgot password" message={message} error={error} onSubmit={submit} email={email} setEmail={setEmail} button="Send OTP" footer={<Link to="/login">Back to login</Link>} />;
}

function AuthPanel({ title, message, error, onSubmit, email, setEmail, button, footer }) {
  return (
    <main className="grid min-h-screen place-items-center bg-slate-50 px-4">
      <form onSubmit={onSubmit} className="w-full max-w-md rounded-lg border border-slate-200 bg-white p-8 shadow-soft">
        <h1 className="text-2xl font-bold text-slate-950">{title}</h1>
        {message ? <p className="mt-4 rounded-lg bg-green-50 p-3 text-sm font-semibold text-green-700">{message}</p> : null}
        {error ? <p className="mt-4 rounded-lg bg-red-50 p-3 text-sm font-semibold text-red-700">{error}</p> : null}
        <label className="mt-6 block">
          <span className="mb-1 block text-sm font-semibold text-slate-700">Email</span>
          <input className="form-field" type="email" required value={email} onChange={(event) => setEmail(event.target.value)} />
        </label>
        <button className="btn-primary mt-6 w-full">{button}</button>
        <div className="mt-5 text-center text-sm font-semibold text-brand-700">{footer}</div>
      </form>
    </main>
  );
}
