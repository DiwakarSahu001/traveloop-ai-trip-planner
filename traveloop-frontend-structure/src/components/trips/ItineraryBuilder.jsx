function ItineraryBuilder() {
  const itinerary = [
    {
      day: 1,
      activity: 'Beach Visit',
    },
    {
      day: 2,
      activity: 'Water Sports',
    },
  ]

  return (
    <div className='p-5'>
      <h1 className='text-3xl font-bold mb-5'>
        Itinerary Builder
      </h1>

      <div className='flex flex-col gap-5'>
        {itinerary.map((item) => (
          <div
            key={item.day}
            className='shadow-lg p-5 rounded-lg'
          >
            <h2 className='text-xl font-bold'>
              Day {item.day}
            </h2>

            <p>{item.activity}</p>
          </div>
        ))}
      </div>
    </div>
  )
}

export default ItineraryBuilder