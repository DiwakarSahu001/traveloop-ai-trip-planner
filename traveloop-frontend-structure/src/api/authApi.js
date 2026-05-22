import axiosInstance from './axiosInstance'

export const loginUser = async (data) => {
  return axiosInstance.post('/auth/login', data)
}