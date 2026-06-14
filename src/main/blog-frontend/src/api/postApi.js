import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'
import { tokenStorage } from '../utils/tokenStorage'

function currentUserId() {
  return tokenStorage.getUser()?.id
}

export const postApi = {
  async getPosts(params = {}) {
    if (isLocalMockEnabled()) {
      return localMock.getPosts(params, currentUserId())
    }
    const res = await axiosClient.get('/posts', { params })
    return res.data
  },

  async getTrending() {
    if (isLocalMockEnabled()) {
      return localMock.getTrendingPosts(currentUserId())
    }
    const res = await axiosClient.get('/posts/trending')
    return res.data
  },

  async getBySlug(slug) {
    if (isLocalMockEnabled()) {
      return localMock.getPostBySlug(slug, currentUserId())
    }
    const res = await axiosClient.get(`/posts/${slug}`)
    return res.data
  },

  async getMyPosts(params = {}) {
    if (isLocalMockEnabled()) {
      return localMock.getPosts({ ...params, my: true }, currentUserId())
    }
    const res = await axiosClient.get('/posts/my', { params })
    return res.data
  },

  async create(data) {
    if (isLocalMockEnabled()) {
      return localMock.createPost(data, currentUserId())
    }
    const res = await axiosClient.post('/posts', data)
    return res.data
  },

  async update(id, data) {
    if (isLocalMockEnabled()) {
      return localMock.updatePost(id, data, currentUserId())
    }
    const res = await axiosClient.put(`/posts/${id}`, data)
    return res.data
  },

  async remove(id) {
    if (isLocalMockEnabled()) {
      return localMock.deletePost(id)
    }
    await axiosClient.delete(`/posts/${id}`)
  },

  async like(id) {
    if (isLocalMockEnabled()) {
      return localMock.toggleLike(id, currentUserId())
    }
    const res = await axiosClient.post(`/posts/${id}/like`)
    return res.data
  },

  async unlike(id) {
    if (isLocalMockEnabled()) {
      return localMock.toggleLike(id, currentUserId())
    }
    await axiosClient.delete(`/posts/${id}/like`)
  },

  async bookmark(id) {
    if (isLocalMockEnabled()) {
      return localMock.toggleBookmark(id, currentUserId())
    }
    const res = await axiosClient.post(`/posts/${id}/bookmark`)
    return res.data
  },

  async unbookmark(id) {
    if (isLocalMockEnabled()) {
      return localMock.toggleBookmark(id, currentUserId())
    }
    await axiosClient.delete(`/posts/${id}/bookmark`)
  },
}
