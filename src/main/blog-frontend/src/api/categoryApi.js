import axiosClient from './axiosClient'
import { localMock, isLocalMockEnabled } from './localMock'

export const categoryApi = {
  async getAll() {
    if (isLocalMockEnabled()) {
      return localMock.getCategories()
    }
    const res = await axiosClient.get('/categories')
    return res.data
  },

  async getBySlug(slug) {
    if (isLocalMockEnabled()) {
      const cats = await localMock.getCategories()
      const cat = cats.find((c) => c.slug === slug)
      if (!cat) throw { response: { status: 404 } }
      return cat
    }
    const res = await axiosClient.get(`/categories/${slug}`)
    return res.data
  },

  async create(data) {
    const res = await axiosClient.post('/categories', data)
    return res.data
  },

  async update(id, data) {
    const res = await axiosClient.put(`/categories/${id}`, data)
    return res.data
  },

  async remove(id) {
    await axiosClient.delete(`/categories/${id}`)
  },
}
