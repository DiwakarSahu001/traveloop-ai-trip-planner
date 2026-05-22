function TripDetails() {
  const trip = {
    name: 'Goa Trip',
    days: 5,
    budget: 20000,
    destination: 'Goa',
  }

  return (
    <div className='p-5'>
      <h1 className='text-4xl font-bold'>
        {trip.name}
      </h1>

      <div className='mt-5 flex flex-col gap-3'>
        <p>
          <strong>Destination:</strong>{' '}
          {trip.destination}
        </p>

        <p>
          <strong>Days:</strong> {trip.days}
        </p>

        <p>
          <strong>Budget:</strong> ₹{trip.budget}
        </p>
      </div>
    </div>
  )
}

export default TripDetails