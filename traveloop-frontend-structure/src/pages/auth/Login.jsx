import { useState } from 'react'

import { useNavigate } from 'react-router-dom'

import { loginUser } from '../../api/authApi'

function Login() {
  const navigate = useNavigate()

  const [email, setEmail] = useState('')

  const [password, setPassword] =
    useState('')

  const handleLogin = async (e) => {
    e.preventDefault()

    try {
      const data = await loginUser({
        email,
        password,
      })

      localStorage.setItem(
        'token',
        data.token
      )

      navigate('/dashboard')
    } catch (error) {
      console.log(error)
    }
  }

  return (
    <div className='h-screen flex items-center justify-center'>
      <form
        onSubmit={handleLogin}
        className='w-[350px] shadow-lg p-6 rounded-lg'
      >
        <h1 className='text-3xl font-bold mb-5'>
          Login
        </h1>

        <input
          type='email'
          placeholder='Email'
          className='border p-2 w-full mb-4'
          onChange={(e) =>
            setEmail(e.target.value)
          }
        />

        <input
          type='password'
          placeholder='Password'
          className='border p-2 w-full mb-4'
          onChange={(e) =>
            setPassword(e.target.value)
          }
        />

        <button className='bg-black text-white px-4 py-2 w-full rounded'>
          Login
        </button>
      </form>
    </div>
  )
}

export default Login