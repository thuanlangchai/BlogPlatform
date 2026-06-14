import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'

export const tagApi = {
  async getAll() {
    if (isLocalMockEnabled()) {
      return localMock.getTags()
    }
    const res = await axiosClient.get('/tags')
    return res.data
  },

  async getBySlug(slug) {
    if (isLocalMockEnabled()) {
      const tags = await localMock.getTags()
      const tag = tags.find((t) => t.slug === slug)
      if (!tag) throw { response: { status: 404 } }
      return tag
    }
    const res = await axiosClient.get(`/tags/${slug}`)
    return res.data
  },

  async create(data) {
    const res = await axiosClient.post('/tags', data)
    return res.data
  },

  async update(id, data) {
    const res = await axiosClient.put(`/tags/${id}`, data)
    return res.data
  },

  async remove(id) {
    await axiosClient.delete(`/tags/${id}`)
  },
}
