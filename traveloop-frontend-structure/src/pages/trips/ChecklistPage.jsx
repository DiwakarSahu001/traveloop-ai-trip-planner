function ChecklistPage() {
  const items = [
    'Clothes',
    'Passport',
    'Mobile Charger',
    'Camera',
    'Shoes',
  ]

  return (
    <div className='p-5'>
      <h1 className='text-3xl font-bold mb-5'>
        Packing Checklist
      </h1>

      <div className='flex flex-col gap-3'>
        {items.map((item, index) => (
          <div
            key={index}
            className='shadow-lg p-4 rounded flex items-center gap-3'
          >
            <input type='checkbox' />

            <p>{item}</p>
          </div>
        ))}
      </div>
    </div>
  )
}

export default ChecklistPage