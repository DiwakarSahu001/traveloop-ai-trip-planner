import TripCard from '../../components/trips/TripCard'

function MyTrips() {
  const trips = [
    {
      id: 1,
      name: 'Goa Trip',
      days: 5,
    },
    {
      id: 2,
      name: 'Manali Trip',
      days: 7,
    },
  ]

  return (
    <div>
      <h1 className='text-3xl font-bold mb-5'>
        My Trips
      </h1>

      <div className='grid grid-cols-3 gap-5'>
        {trips.map((trip) => (
          <TripCard
            key={trip.id}
            trip={trip}
          />
        ))}
      </div>
    </div>
  )
}

export default MyTrips