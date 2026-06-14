import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { postApi } from '../api/postApi'
import Button from '../components/common/Button'
import Spinner from '../components/common/Spinner'
import { formatDate } from '../utils/formatDate'

export default function AuthorDashboard() {
  const [posts, setPosts] = useState([])
  const [loading, setLoading] = useState(true)

  const loadPosts = () => {
    setLoading(true)
    postApi
      .getMyPosts({ size: 50 })
      .then((data) => setPosts(data.content))
      .catch(console.error)
      .finally(() => setLoading(false))
  }

  useEffect(() => {
    loadPosts()
  }, [])

  const handleDelete = async (id) => {
    if (!confirm('Delete this post?')) return
    await postApi.remove(id)
    loadPosts()
  }

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  return (
    <div>
      <div className="flex items-center justify-between">
        <div>
          <h1 className="text-2xl font-bold text-gray-900">My Posts</h1>
          <p className="text-sm text-gray-500">Manage your articles</p>
        </div>
        <Link to="/author/posts/new">
          <Button>New Post</Button>
        </Link>
      </div>

      <div className="mt-6 overflow-x-auto rounded-xl border border-gray-200 bg-white">
        <table className="w-full text-left text-sm">
          <thead className="border-b bg-gray-50 text-xs uppercase text-gray-500">
            <tr>
              <th className="px-4 py-3">Title</th>
              <th className="px-4 py-3">Status</th>
              <th className="px-4 py-3">Views</th>
              <th className="px-4 py-3">Date</th>
              <th className="px-4 py-3">Actions</th>
            </tr>
          </thead>
          <tbody>
            {posts.map((post) => (
              <tr key={post.id} className="border-b last:border-0">
                <td className="px-4 py-3 font-medium text-gray-900">
                  <Link
                    to={`/posts/${post.slug}`}
                    className="hover:text-primary-600"
                  >
                    {post.title}
                  </Link>
                </td>
                <td className="px-4 py-3">
                  <span
                    className={`rounded-full px-2 py-0.5 text-xs font-medium ${
                      post.status === 'PUBLISHED'
                        ? 'bg-green-100 text-green-700'
                        : 'bg-yellow-100 text-yellow-700'
                    }`}
                  >
                    {post.status}
                  </span>
                </td>
                <td className="px-4 py-3 text-gray-500">{post.viewCount}</td>
                <td className="px-4 py-3 text-gray-500">
                  {formatDate(post.createdAt)}
                </td>
                <td className="px-4 py-3">
                  <div className="flex gap-2">
                    <Link to={`/author/posts/${post.id}/edit`}>
                      <Button variant="ghost" size="sm">
                        Edit
                      </Button>
                    </Link>
                    <Button
                      variant="ghost"
                      size="sm"
                      onClick={() => handleDelete(post.id)}
                      className="text-red-600"
                    >
                      Delete
                    </Button>
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
        {posts.length === 0 && (
          <p className="p-8 text-center text-gray-500">No posts yet.</p>
        )}
      </div>
    </div>
  )
}
