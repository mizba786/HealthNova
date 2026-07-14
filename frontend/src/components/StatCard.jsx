export default function StatCard({ label, value, icon: Icon }) {
  return (
    <div className="rounded-lg border border-slate-200 bg-white p-5 shadow-sm">
      <div className="flex items-center justify-between gap-4">
        <div>
          <p className="text-xs font-semibold uppercase tracking-wide text-slate-500">{label}</p>
          <p className="mt-2 text-2xl font-bold text-slate-950">{value ?? 0}</p>
        </div>
        {Icon ? <Icon className="h-7 w-7 text-brand-600" /> : null}
      </div>
    </div>
  );
}
