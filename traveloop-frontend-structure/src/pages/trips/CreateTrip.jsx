function CreateTrip() {
  return (
    <div className='p-5'>
      <h1 className='text-3xl font-bold mb-5'>Create Trip</h1>

      <input
        type='text'
        placeholder='Trip Name'
        className='border p-2 w-full mb-4'
      />

      <textarea
        placeholder='Trip Description'
        className='border p-2 w-full mb-4'
      />

      <button className='bg-green-500 text-white px-4 py-2'>
        Create
      </button>
    </div>
  )
}

export default CreateTrip