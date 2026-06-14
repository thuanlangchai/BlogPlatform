import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'
import { tokenStorage, createMockToken } from '../utils/tokenStorage'

const useMockAuth =
  isLocalMockEnabled() || import.meta.env.VITE_USE_MOCK_AUTH === 'true'

export const authApi = {
  async register(data) {
    if (useMockAuth) {
      return localMock.register(data)
    }
    const res = await axiosClient.post('/auth/register', data)
    return res.data
  },

  async login(credentials) {
    if (useMockAuth) {
      const result = await localMock.login(credentials)
      tokenStorage.setAccessToken(result.accessToken)
      tokenStorage.setRefreshToken(result.refreshToken)
      tokenStorage.setUser(result.user)
      return result
    }
    const res = await axiosClient.post('/auth/login', credentials)
    const data = res.data
    tokenStorage.setAccessToken(data.accessToken)
    tokenStorage.setRefreshToken(data.refreshToken)
    tokenStorage.setUser(data.user)
    return data
  },

  async logout() {
    if (!useMockAuth) {
      try {
        await axiosClient.post('/auth/logout')
      } catch {
        /* ignore */
      }
    }
    tokenStorage.clear()
  },

  async refresh() {
    const refreshToken = tokenStorage.getRefreshToken()
    if (useMockAuth) {
      const user = tokenStorage.getUser()
      if (!user) throw new Error('No session')
      const accessToken = createMockToken(user.id)
      tokenStorage.setAccessToken(accessToken)
      return { accessToken, refreshToken, expiresIn: 900 }
    }
    const res = await axiosClient.post('/auth/refresh', { refreshToken })
    const data = res.data
    tokenStorage.setAccessToken(data.accessToken)
    tokenStorage.setRefreshToken(data.refreshToken)
    return data
  },

  async forgotPassword(email) {
    if (useMockAuth) {
      return { message: 'If the email exists, a reset link has been sent.' }
    }
    const res = await axiosClient.post('/auth/forgot-password', { email })
    return res.data
  },

  async resetPassword(data) {
    if (useMockAuth) {
      return { message: 'Password reset successful' }
    }
    const res = await axiosClient.post('/auth/reset-password', data)
    return res.data
  },

  async verifyEmail(token) {
    if (useMockAuth) {
      return { message: 'Email verified' }
    }
    const res = await axiosClient.post('/auth/verify-email', { token })
    return res.data
  },
}
