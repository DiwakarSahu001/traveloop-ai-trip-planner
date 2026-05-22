import axios from 'axios'

export const askAI = async (prompt) => {
  const response = await axios.post(
    'YOUR_AI_API_ENDPOINT',
    {
      prompt,
    }
  )

  return response.data
}