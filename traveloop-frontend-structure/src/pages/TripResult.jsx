import { useSelector } from "react-redux";

export default function TripResult() {
  const plan = useSelector((state) => state.trip.plan);

  if (!plan) {
    return <div className="p-6">No trip generated yet.</div>;
  }

  return (
    <div className="max-w-2xl mx-auto mt-10 p-6 bg-white shadow">
      <h2 className="text-2xl font-bold mb-3">
        Trip to {plan.destination}
      </h2>

      <p className="mb-2">Budget: ₹{plan.budget}</p>

      <h3 className="font-semibold mt-4">Itinerary:</h3>
      <ul className="list-disc pl-5">
        {plan.itinerary.map((item, i) => (
          <li key={i}>{item}</li>
        ))}
      </ul>
    </div>
  );
}