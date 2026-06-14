import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { userApi } from '../api/userApi'
import PostList from '../components/post/PostList'
import Pagination from '../components/common/Pagination'

export default function BookmarksPage() {
  const [data, setData] = useState({ content: [], totalPages: 1 })
  const [page, setPage] = useState(0)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    setLoading(true)
    userApi
      .getBookmarks({ page, size: 9 })
      .then(setData)
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [page])

  return (
    <div>
      <h1 className="text-2xl font-bold text-gray-900">My Bookmarks</h1>
      <p className="mt-1 text-sm text-gray-500">
        Posts you've saved for later
      </p>

      <div className="mt-6">
        <PostList posts={data.content} loading={loading} />
      </div>

      {!loading && data.content.length === 0 && (
        <p className="py-8 text-center text-gray-500">
          No bookmarks yet.{' '}
          <Link to="/" className="text-primary-600 hover:underline">
            Browse posts
          </Link>
        </p>
      )}

      <div className="mt-8">
        <Pagination
          page={page}
          totalPages={data.totalPages}
          onPageChange={setPage}
        />
      </div>
    </div>
  )
}
