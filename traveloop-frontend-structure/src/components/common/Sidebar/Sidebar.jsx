import { Link } from 'react-router-dom'

function Sidebar() {
  return (
    <div className='w-[250px] h-screen bg-black text-white p-5'>
      <h1 className='text-2xl font-bold mb-10'>Traveloop</h1>

      <div className='flex flex-col gap-5'>
        <Link to='/dashboard'>Dashboard</Link>
        <Link to='/create-trip'>Create Trip</Link>
        <Link to='/my-trips'>My Trips</Link>
        <Link to='/ai-planner'>AI Planner</Link>
      </div>
    </div>
  )
}

export default Sidebar