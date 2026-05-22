// import ChatWindow from '../../ai/components/AIChatbot/ChatWindow'

// import ActivityRecommendations from '../../ai/components/RecommendationAI/ActivityRecommendations'

// function AIPlanner() {
//   return (
//     <div className='p-5'>
//       <h1 className='text-3xl font-bold mb-5'>
//         AI Planner
//       </h1>

//       <ChatWindow />

//       <ActivityRecommendations />
//     </div>
//   )
// }

// export default AIPlanner


import { useState } from "react";
import { useDispatch } from "react-redux";
import { setTripPlan } from "../redux/slices/tripSlice";
import { useNavigate } from "react-router-dom";

export default function AiPlanner() {
  const [form, setForm] = useState({
    destination: "",
    days: "",
    budget: ""
  });

  const dispatch = useDispatch();
  const navigate = useNavigate();

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const generatePlan = async (e) => {
    e.preventDefault();

    // mock AI response (backend baad me connect hoga)
    const mockPlan = {
      destination: form.destination,
      itinerary: [
        "Day 1: Local sightseeing",
        "Day 2: Adventure activities",
        "Day 3: Shopping & food tour"
      ],
      budget: form.budget
    };

    dispatch(setTripPlan(mockPlan));
    navigate("/trip-result");
  };

  return (
    <div className="max-w-xl mx-auto mt-10 p-6 bg-white shadow rounded">
      <h2 className="text-2xl font-bold mb-4">AI Trip Planner</h2>

      <form onSubmit={generatePlan} className="space-y-4">
        <input
          type="text"
          name="destination"
          placeholder="Destination"
          className="w-full border p-2"
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="days"
          placeholder="No. of Days"
          className="w-full border p-2"
          onChange={handleChange}
          required
        />

        <input
          type="number"
          name="budget"
          placeholder="Budget"
          className="w-full border p-2"
          onChange={handleChange}
          required
        />

        <button className="w-full bg-blue-600 text-white p-2">
          Generate Plan
        </button>
      </form>
    </div>
  );
}