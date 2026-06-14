import { useEffect, useState } from 'react'
import { useParams } from 'react-router-dom'
import { postApi } from '../api/postApi'
import { categoryApi } from '../api/categoryApi'
import { tagApi } from '../api/tagApi'
import PostForm from '../components/post/PostForm'
import Spinner from '../components/common/Spinner'

export default function PostEditorPage() {
  const { id } = useParams()
  const isEdit = Boolean(id)
  const [post, setPost] = useState(null)
  const [categories, setCategories] = useState([])
  const [tags, setTags] = useState([])
  const [loading, setLoading] = useState(isEdit)

  useEffect(() => {
    Promise.all([categoryApi.getAll(), tagApi.getAll()]).then(([cats, tgs]) => {
      setCategories(cats)
      setTags(tgs)
    })
  }, [])

  useEffect(() => {
    if (!isEdit) return
    postApi
      .getMyPosts({ size: 100 })
      .then((data) => {
        const found = data.content.find((p) => p.id === id)
        setPost(found)
      })
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [id, isEdit])

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  return (
    <div>
      <h1 className="mb-6 text-2xl font-bold text-gray-900">
        {isEdit ? 'Edit Post' : 'New Post'}
      </h1>
      <PostForm
        initial={post}
        categories={categories}
        tags={tags}
      />
    </div>
  )
}
