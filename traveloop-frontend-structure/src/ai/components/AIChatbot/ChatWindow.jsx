import { useState } from 'react'

function ChatWindow() {
  const [message, setMessage] = useState('')

  const sendMessage = () => {
    console.log(message)
  }

  return (
    <div className='border p-5 rounded-lg'>
      <h1 className='text-xl font-bold mb-3'>AI Travel Assistant</h1>

      <input
        type='text'
        placeholder='Ask AI...'
        className='border p-2 w-full'
        onChange={(e) => setMessage(e.target.value)}
      />

      <button
        onClick={sendMessage}
        className='bg-blue-500 text-white px-4 py-2 mt-3'
      >
        Send
      </button>
    </div>
  )
}

export default ChatWindow