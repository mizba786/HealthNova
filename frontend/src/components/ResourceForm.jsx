import { useEffect, useState } from "react";
import { resourceApi } from "../api/services";
import { FiSave, FiEye, FiEyeOff } from "react-icons/fi";
import { inputType, labelFor } from "../config/fields";

export default function ResourceForm({
  fields = [],
  onSubmit,
  submitLabel = "Save",
  initial = {},
}) {
  const [values, setValues] = useState(initial);
  const [departments, setDepartments] = useState([]);
  const [labTests, setLabTests] = useState([]);
  const [submitting, setSubmitting] = useState(false);
  const [showPassword, setShowPassword] = useState(false);

  useEffect(() => {
    setValues(initial);
  }, [initial]);

  useEffect(() => {
    async function loadDepartments() {
      try {
        const data = await resourceApi.list("departments");

        setDepartments(
          data.filter((d) => d.status === "ACTIVE")
        );
      } catch (err) {
        console.error(err);
      }
    }

    async function loadLabTests() {
      try {
        const data = await resourceApi.list("labTestMasters");

        setLabTests(
          data.filter((test) => test.status === "ACTIVE")
        );
      } catch (err) {
        console.error(err);
      }
    }

   if (fields.includes("department")) {
  loadDepartments();
}

if (fields.includes("labTestId")) {
  loadLabTests();
}
  }, []);

  async function handleSubmit(event) {
    event.preventDefault();
    setSubmitting(true);

    try {
      await onSubmit(values);
      setValues(initial);
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <form
      onSubmit={handleSubmit}
      className="grid gap-4 rounded-lg border border-slate-200 bg-white p-5 shadow-sm md:grid-cols-2"
    >
      {fields.map((field) => (
        <label
          key={field}
          className={
            field === "address" ||
            field === "plan" ||
            field === "assessment"
              ? "md:col-span-2"
              : ""
          }
        >
          <span className="mb-1 block text-sm font-semibold text-slate-700">
            {labelFor(field)}
          </span>

          {field === "gender" ? (

            <select
              className="form-field"
              required
              value={values[field] ?? ""}
              onChange={(event) =>
                setValues((current) => ({
                  ...current,
                  [field]: event.target.value,
                }))
              }
            >
              <option value="">Select Gender</option>
              <option value="Male">Male</option>
              <option value="Female">Female</option>
              <option value="Other">Other</option>
            </select>
) : field === "bloodGroup" ? (

  <select
    className="form-field"
    required
    value={values[field] ?? ""}
    onChange={(event) =>
      setValues((current) => ({
        ...current,
        [field]: event.target.value,
      }))
    }
  >
    <option value="">Select Blood Group</option>
    <option value="A+">A+</option>
    <option value="A-">A-</option>
    <option value="B+">B+</option>
    <option value="B-">B-</option>
    <option value="AB+">AB+</option>
    <option value="AB-">AB-</option>
    <option value="O+">O+</option>
    <option value="O-">O-</option>
  </select>


          ) : field === "department" ? (

            <select
              className="form-field"
              required
              value={values[field] ?? ""}
              onChange={(event) =>
                setValues((current) => ({
                  ...current,
                  [field]: event.target.value,
                }))
              }
            >
              <option value="">Select Department</option>

              {departments.map((department) => (
                <option
                  key={department.departmentId}
                  value={department.departmentName}
                >
                  {department.departmentName}
                </option>
              ))}
            </select>

          ) : field === "labTestId" ? (

            <select
              className="form-field"
              required
              value={values[field] ?? ""}
              onChange={(event) =>
                setValues((current) => ({
                  ...current,
                  [field]: event.target.value,
                }))
              }
            >
              <option value="">Select Lab Test</option>

              {labTests.map((test) => (
                <option
                  key={test.labTestId}
                  value={test.labTestId}
                >
                  {test.testName}
                </option>
              ))}
            </select>
) : field === "paymentMethod" ? (

  <select
    className="form-field"
    required
    value={values[field] ?? ""}
    onChange={(event) =>
      setValues((current) => ({
        ...current,
        [field]: event.target.value,
      }))
    }
  >
    <option value="">Select Payment Method</option>
    <option value="CASH">Cash</option>
    <option value="UPI">UPI</option>
    <option value="CARD">Card</option>
    <option value="NET_BANKING">Net Banking</option>
  </select>


          ) : field === "availability" ? (

            <select
              className="form-field"
              required
              value={values[field] ?? "AVAILABLE"}
              onChange={(event) =>
                setValues((current) => ({
                  ...current,
                  [field]: event.target.value,
                }))
              }
            >
              <option value="AVAILABLE">Available</option>
              <option value="ON_LEAVE">On Leave</option>
            </select>
) : field === "shift" ? (

  <select
    className="form-field"
    required
    value={values[field] ?? ""}
    onChange={(event) =>
      setValues((current) => ({
        ...current,
        [field]: event.target.value,
      }))
    }
  >
    <option value="">Select Shift</option>
    <option value="Morning">Morning</option>
    <option value="Afternoon">Afternoon</option>
    <option value="Evening">Evening</option>
    <option value="Night">Night</option>
  </select>
          ) : field === "password" ? (

            <div className="relative">
              <input
                className="form-field pr-10"
                type={showPassword ? "text" : "password"}
                required
                value={values[field] ?? ""}
                onChange={(event) =>
                  setValues((current) => ({
                    ...current,
                    [field]: event.target.value,
                  }))
                }
              />

              <button
                type="button"
                className="absolute right-3 top-1/2 -translate-y-1/2 text-gray-500"
                onClick={() =>
                  setShowPassword(!showPassword)
                }
              >
                {showPassword ? (
                  <FiEyeOff size={18} />
                ) : (
                  <FiEye size={18} />
                )}
              </button>
            </div>

          ) : (

            <input
              className="form-field"
              type={inputType(field)}
              required={!["address", "remarks"].includes(field)}
              value={values[field] ?? ""}
              onChange={(event) =>
                setValues((current) => ({
                  ...current,
                  [field]: event.target.value,
                }))
              }
            />

          )}
        </label>
      ))}

      <div className="md:col-span-2">
        <button
          className="btn-primary"
          disabled={submitting}
        >
          <FiSave />
          {submitting ? "Saving..." : submitLabel}
        </button>
      </div>
    </form>
  );
}