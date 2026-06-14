import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'
import { tokenStorage } from '../utils/tokenStorage'

export const commentApi = {
  async getByPost(postId, params = {}) {
    if (isLocalMockEnabled()) {
      return localMock.getComments(postId)
    }
    const res = await axiosClient.get(`/posts/${postId}/comments`, { params })
    return res.data
  },

  async create(postId, data) {
    if (isLocalMockEnabled()) {
      return localMock.createComment(postId, tokenStorage.getUser().id, data)
    }
    const res = await axiosClient.post(`/posts/${postId}/comments`, data)
    return res.data
  },

  async update(id, data) {
    const res = await axiosClient.put(`/comments/${id}`, data)
    return res.data
  },

  async remove(id) {
    await axiosClient.delete(`/comments/${id}`)
  },
}
