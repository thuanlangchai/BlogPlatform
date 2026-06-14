import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'
import { tokenStorage } from '../utils/tokenStorage'

export const adminApi = {
  async getDashboard() {
    if (isLocalMockEnabled()) {
      return localMock.getDashboard()
    }
    const res = await axiosClient.get('/admin/dashboard')
    return res.data
  },

  async getUsers() {
    if (isLocalMockEnabled()) {
      return localMock.getAdminUsers()
    }
    const res = await axiosClient.get('/admin/users')
    return res.data
  },

  async lockUser(id) {
    if (isLocalMockEnabled()) {
      return localMock.lockUser(id)
    }
    await axiosClient.patch(`/admin/users/${id}/lock`)
  },

  async unlockUser(id) {
    if (isLocalMockEnabled()) {
      return localMock.unlockUser(id)
    }
    await axiosClient.patch(`/admin/users/${id}/unlock`)
  },

  async assignRoles(id, roles) {
    if (isLocalMockEnabled()) {
      return localMock.assignRoles(id, roles)
    }
    const res = await axiosClient.patch(`/admin/users/${id}/roles`, { roles })
    return res.data
  },

  async getAllPosts(params = {}) {
    if (isLocalMockEnabled()) {
      return localMock.getPosts({ ...params, status: params.status }, tokenStorage.getUser()?.id)
    }
    const res = await axiosClient.get('/admin/posts', { params })
    return res.data
  },
}
