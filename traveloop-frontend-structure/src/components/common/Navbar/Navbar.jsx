function Navbar() {
  return (
    <div className='bg-black text-white p-4 flex justify-between'>
      <h1 className='font-bold text-xl'>Traveloop</h1>

      <div className='flex gap-5'>
        <button>Trips</button>
        <button>AI Planner</button>
        <button>Profile</button>
      </div>
    </div>
  )
}

export default Navbar