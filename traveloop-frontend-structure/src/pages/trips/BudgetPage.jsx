function BudgetPage() {
  const budget = {
    hotel: 10000,
    food: 5000,
    transport: 3000,
  }

  const total =
    budget.hotel +
    budget.food +
    budget.transport

  return (
    <div className='p-5'>
      <h1 className='text-3xl font-bold mb-5'>
        Budget Breakdown
      </h1>

      <div className='flex flex-col gap-4'>
        <div className='shadow-lg p-4 rounded'>
          Hotel: ₹{budget.hotel}
        </div>

        <div className='shadow-lg p-4 rounded'>
          Food: ₹{budget.food}
        </div>

        <div className='shadow-lg p-4 rounded'>
          Transport: ₹{budget.transport}
        </div>

        <div className='bg-black text-white p-4 rounded text-xl'>
          Total Budget: ₹{total}
        </div>
      </div>
    </div>
  )
}

export default BudgetPage