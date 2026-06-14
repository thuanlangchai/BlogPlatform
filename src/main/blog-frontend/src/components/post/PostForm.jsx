import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import Input from '../common/Input'
import Textarea from '../common/Textarea'
import Button from '../common/Button'
import Alert from '../common/Alert'
import { postApi } from '../../api/postApi'

export default function PostForm({ initial, categories, tags, onSuccess }) {
  const navigate = useNavigate()
  const [form, setForm] = useState({
    title: initial?.title || '',
    content: initial?.content || '',
    excerpt: initial?.excerpt || '',
    categoryId: initial?.categoryId || initial?.category?.id || '',
    tagIds: initial?.tagIds || initial?.tags?.map((t) => t.id) || [],
    status: initial?.status || 'DRAFT',
  })
  const [error, setError] = useState('')
  const [loading, setLoading] = useState(false)

  const handleChange = (e) => {
    const { name, value } = e.target
    setForm((prev) => ({ ...prev, [name]: value }))
  }

  const toggleTag = (tagId) => {
    setForm((prev) => ({
      ...prev,
      tagIds: prev.tagIds.includes(tagId)
        ? prev.tagIds.filter((id) => id !== tagId)
        : [...prev.tagIds, tagId],
    }))
  }

  const handleSubmit = async (e) => {
    e.preventDefault()
    setError('')
    setLoading(true)
    try {
      const payload = {
        ...form,
        categoryId: Number(form.categoryId),
        tagIds: form.tagIds.map(Number),
      }
      const result = initial?.id
        ? await postApi.update(initial.id, payload)
        : await postApi.create(payload)
      onSuccess?.(result)
      navigate(`/posts/${result.slug}`)
    } catch (err) {
      setError(err.response?.data?.message || 'Failed to save post')
    } finally {
      setLoading(false)
    }
  }

  return (
    <form onSubmit={handleSubmit} className="mx-auto max-w-3xl space-y-5">
      {error && <Alert type="error">{error}</Alert>}

      <Input
        label="Title"
        name="title"
        value={form.title}
        onChange={handleChange}
        required
        minLength={5}
      />

      <Textarea
        label="Content"
        name="content"
        value={form.content}
        onChange={handleChange}
        required
        minLength={50}
        rows={12}
      />

      <Textarea
        label="Excerpt"
        name="excerpt"
        value={form.excerpt}
        onChange={handleChange}
        rows={3}
        maxLength={500}
      />

      <div>
        <label className="mb-1 block text-sm font-medium text-gray-700">Category</label>
        <select
          name="categoryId"
          value={form.categoryId}
          onChange={handleChange}
          required
          className="w-full rounded-lg border border-gray-300 px-3 py-2 text-sm"
        >
          <option value="">Select category</option>
          {categories.map((c) => (
            <option key={c.id} value={c.id}>
              {c.name}
            </option>
          ))}
        </select>
      </div>

      <div>
        <label className="mb-2 block text-sm font-medium text-gray-700">Tags</label>
        <div className="flex flex-wrap gap-2">
          {tags.map((tag) => (
            <button
              key={tag.id}
              type="button"
              onClick={() => toggleTag(tag.id)}
              className={`rounded-full px-3 py-1 text-xs font-medium transition-colors ${
                form.tagIds.includes(tag.id)
                  ? 'bg-primary-600 text-white'
                  : 'bg-gray-100 text-gray-600 hover:bg-gray-200'
              }`}
            >
              {tag.name}
            </button>
          ))}
        </div>
      </div>

      <div>
        <label className="mb-1 block text-sm font-medium text-gray-700">Status</label>
        <select
          name="status"
          value={form.status}
          onChange={handleChange}
          className="w-full rounded-lg border border-gray-300 px-3 py-2 text-sm"
        >
          <option value="DRAFT">Draft</option>
          <option value="PUBLISHED">Published</option>
        </select>
      </div>

      <div className="flex gap-3">
        <Button type="submit" loading={loading}>
          {initial?.id ? 'Update Post' : 'Create Post'}
        </Button>
        <Button type="button" variant="secondary" onClick={() => navigate(-1)}>
          Cancel
        </Button>
      </div>
    </form>
  )
}
