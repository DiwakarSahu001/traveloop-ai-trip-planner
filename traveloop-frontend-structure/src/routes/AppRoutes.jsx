import { BrowserRouter, Routes, Route } from 'react-router-dom'

import Login from '../pages/auth/Login'
import Signup from '../pages/auth/Signup'

import Dashboard from '../pages/dashboard/Dashboard'

import CreateTrip from '../pages/trips/CreateTrip'
import MyTrips from '../pages/trips/MyTrips'
import TripDetails from '../pages/trips/TripDetails'
import ItineraryBuilder from '../pages/trips/ItineraryBuilder'
import BudgetPage from '../pages/trips/BudgetPage'
import ChecklistPage from '../pages/trips/ChecklistPage'

import AIPlanner from '../pages/ai/AIPlanner'
import TripResult from '../pages/TripResult'   // ✅ ADDED

import PrivateRoutes from './PrivateRoutes'

function AppRoutes() {
  return (
    <BrowserRouter>
      <Routes>
        {/* Auth */}
        <Route path='/' element={<Login />} />
        <Route path='/signup' element={<Signup />} />

        {/* Dashboard */}
        <Route
          path='/dashboard'
          element={
            <PrivateRoutes>
              <Dashboard />
            </PrivateRoutes>
          }
        />

        {/* Trips */}
        <Route
          path='/create-trip'
          element={
            <PrivateRoutes>
              <CreateTrip />
            </PrivateRoutes>
          }
        />

        <Route
          path='/my-trips'
          element={
            <PrivateRoutes>
              <MyTrips />
            </PrivateRoutes>
          }
        />

        <Route
          path='/trip-details'
          element={
            <PrivateRoutes>
              <TripDetails />
            </PrivateRoutes>
          }
        />

        <Route
          path='/itinerary-builder'
          element={
            <PrivateRoutes>
              <ItineraryBuilder />
            </PrivateRoutes>
          }
        />

        <Route
          path='/budget'
          element={
            <PrivateRoutes>
              <BudgetPage />
            </PrivateRoutes>
          }
        />

        <Route
          path='/checklist'
          element={
            <PrivateRoutes>
              <ChecklistPage />
            </PrivateRoutes>
          }
        />

        {/* AI Planner */}
        <Route
          path='/ai-planner'
          element={
            <PrivateRoutes>
              <AIPlanner />
            </PrivateRoutes>
          }
        />

        {/* ✅ NEW: Trip Result Page */}
        <Route
          path='/trip-result'
          element={
            <PrivateRoutes>
              <TripResult />
            </PrivateRoutes>
          }
        />

      </Routes>
    </BrowserRouter>
  )
}

export default AppRoutes