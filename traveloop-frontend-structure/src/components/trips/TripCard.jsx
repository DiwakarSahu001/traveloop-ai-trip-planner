import { useNavigate } from 'react-router-dom'

function TripCard({ trip }) {
  const navigate = useNavigate()

  return (
    <div className='shadow-lg rounded-lg p-5'>
      <h1 className='text-2xl font-bold'>
        {trip.name}
      </h1>

      <p className='mt-2'>
        {trip.days} Days Trip
      </p>

      <button
        onClick={() => navigate('/trip-details')}
        className='bg-black text-white px-4 py-2 mt-4 rounded'
      >
        View Details
      </button>
    </div>
  )
}

export default TripCard