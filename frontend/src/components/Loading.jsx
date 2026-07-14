import { FiLoader } from "react-icons/fi";

export default function Loading({ label = "Loading" }) {
  return (
    <div className="flex items-center justify-center gap-3 rounded-lg border border-slate-200 bg-white p-6 text-sm font-medium text-slate-600">
      <FiLoader className="h-5 w-5 animate-spin text-brand-600" />
      {label}
    </div>
  );
}
