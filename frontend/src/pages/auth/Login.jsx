import { useEffect, useState } from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import {
  FiLock,
  FiLogIn,
  FiMail,
  FiEye,
  FiEyeOff,
} from "react-icons/fi";

import { useAuth } from "../../context/AuthContext";
import { authApi } from "../../api/services";
import { dashboardPath } from "../../utils/roles";

import logo from "../../assests/logo.png";
import background from "../../assests/background.jpeg";

export default function Login() {

  const { login, loading } = useAuth();

  const navigate = useNavigate();

  const location = useLocation();

  const [checkingAdmin, setCheckingAdmin] = useState(true);

  const [form, setForm] = useState({
    email: "",
    password: "",
  });

  const [error, setError] = useState("");

  const [showPassword, setShowPassword] = useState(false);

  useEffect(() => {

    async function checkAdmin() {

      try {

        const exists = await authApi.adminExists();

        if (!exists) {

          navigate("/create-first-admin", {
            replace: true,
          });

          return;
        }

      } catch (err) {

        console.error(err);

      } finally {

        setCheckingAdmin(false);

      }

    }

    checkAdmin();

  }, [navigate]);

  async function handleSubmit(event) {

    event.preventDefault();

    setError("");

    try {

      const auth = await login(form);

      navigate(

        location.state?.from?.pathname ||

        dashboardPath(auth.role),

        { replace: true }

      );

    } catch (err) {

      setError(err.message);

    }

  }

  if (checkingAdmin) {

    return (

      <div className="flex min-h-screen items-center justify-center text-xl font-semibold">

        Loading...

      </div>

    );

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

            Welcome Back

          </h2>

          <p className="mt-2 mb-6 text-center text-slate-500">

            Sign in to continue to HealthNova HMS

          </p>

          {error && (

            <div className="mb-4 rounded-lg border border-red-200 bg-red-50 p-3 text-sm text-red-700">

              {error}

            </div>

          )}

          <label className="block">

            <span className="mb-1 block text-sm font-semibold text-slate-700">

              Email

            </span>

            <div className="relative">

              <FiMail className="absolute left-3 top-3 text-slate-400"/>

              <input
                className="form-field pl-10"
                type="email"
                required
                value={form.email}
                onChange={(e)=>

                  setForm({

                    ...form,

                    email:e.target.value

                  })

                }
              />

            </div>

          </label>

          <label className="mt-4 block">

            <span className="mb-1 block text-sm font-semibold text-slate-700">

              Password

            </span>

            <div className="relative">

              <FiLock className="absolute left-3 top-3 text-slate-400"/>

              <input
                className="form-field pl-10 pr-10"
                type={showPassword ? "text" : "password"}
                required
                value={form.password}
                onChange={(e)=>

                  setForm({

                    ...form,

                    password:e.target.value

                  })

                }
              />

              <button
                type="button"
                className="absolute right-3 top-1/2 -translate-y-1/2"
                onClick={()=>

                  setShowPassword(!showPassword)

                }
              >

                {showPassword ? <FiEyeOff size={20}/> : <FiEye size={20}/>}

              </button>

            </div>

          </label>

          <button
            className="btn-primary mt-6 w-full"
            disabled={loading}
          >

            <FiLogIn/>

            {loading ? "Signing In..." : "Login"}

          </button>

          <div className="mt-5 flex justify-between text-sm">

            <Link
              to="/forgot-password"
              className="font-semibold text-blue-600"
            >

              Forgot Password?

            </Link>

            <Link
              to="/otp-verification"
              className="font-semibold text-gray-600"
            >

              Verify OTP

            </Link>

          </div>

        </form>

      </section>

    </main>

  );

}