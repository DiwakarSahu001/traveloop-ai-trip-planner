import { createSlice } from "@reduxjs/toolkit";

const tripSlice = createSlice({
  name: "trip",
  initialState: {
    plan: null
  },
  reducers: {
    setTripPlan: (state, action) => {
      state.plan = action.payload;
    }
  }
});

export const { setTripPlan } = tripSlice.actions;
export default tripSlice.reducer;