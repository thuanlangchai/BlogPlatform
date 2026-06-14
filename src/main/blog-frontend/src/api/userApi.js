import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'
import { tokenStorage } from '../utils/tokenStorage'

export const userApi = {
  async getMe() {
    if (isLocalMockEnabled()) {
      const user = tokenStorage.getUser()
      if (!user) throw { response: { status: 401 } }
      return user
    }
    const res = await axiosClient.get('/users/me')
    return res.data
  },

  async updateMe(data) {
    if (isLocalMockEnabled()) {
      const updated = await localMock.updateProfile(tokenStorage.getUser().id, data)
      tokenStorage.setUser(updated)
      return updated
    }
    const res = await axiosClient.put('/users/me', data)
    tokenStorage.setUser(res.data)
    return res.data
  },

  async changePassword(data) {
    if (isLocalMockEnabled()) {
      return { message: 'Password changed' }
    }
    const res = await axiosClient.put('/users/me/password', data)
    return res.data
  },

  async getPublicProfile(id) {
    if (isLocalMockEnabled()) {
      return localMock.getUserById(id)
    }
    const res = await axiosClient.get(`/users/${id}`)
    return res.data
  },

  async getBookmarks(params = {}) {
    if (isLocalMockEnabled()) {
      return localMock.getBookmarks(tokenStorage.getUser().id, params)
    }
    const res = await axiosClient.get('/users/me/bookmarks', { params })
    return res.data
  },

  async getNotifications() {
    if (isLocalMockEnabled()) {
      return localMock.getNotifications(tokenStorage.getUser().id)
    }
    const res = await axiosClient.get('/users/me/notifications')
    return res.data
  },

  async markNotificationRead(id) {
    if (isLocalMockEnabled()) {
      return localMock.markNotificationRead(id, tokenStorage.getUser().id)
    }
    await axiosClient.patch(`/users/me/notifications/${id}/read`)
  },
}
