function ActivityRecommendations() {
  const suggestions = [
    'Beach Party',
    'Mountain Hiking',
    'Museum Visit',
  ]

  return (
    <div className='shadow-lg p-5 rounded-lg mt-5'>
      <h1 className='text-2xl font-bold mb-4'>
        AI Recommendations
      </h1>

      <div className='flex flex-col gap-3'>
        {suggestions.map((item, index) => (
          <div
            key={index}
            className='border p-3 rounded'
          >
            {item}
          </div>
        ))}
      </div>
    </div>
  )
}

export default ActivityRecommendations