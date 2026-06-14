import { useEffect, useState } from 'react'
import { postApi } from '../api/postApi'
import { categoryApi } from '../api/categoryApi'
import PostList from '../components/post/PostList'
import PostCard from '../components/post/PostCard'
import Pagination from '../components/common/Pagination'
import Input from '../components/common/Input'
import { useDebounce } from '../hooks/useDebounce'

export default function HomePage() {
  const [posts, setPosts] = useState([])
  const [trending, setTrending] = useState([])
  const [categories, setCategories] = useState([])
  const [loading, setLoading] = useState(true)
  const [page, setPage] = useState(0)
  const [totalPages, setTotalPages] = useState(1)
  const [keyword, setKeyword] = useState('')
  const [category, setCategory] = useState('')
  const [sort, setSort] = useState('createdAt,desc')
  const debouncedKeyword = useDebounce(keyword)

  useEffect(() => {
    categoryApi.getAll().then(setCategories).catch(console.error)
    postApi.getTrending().then(setTrending).catch(console.error)
  }, [])

  useEffect(() => {
    setLoading(true)
    postApi
      .getPosts({
        page,
        size: 9,
        sort,
        keyword: debouncedKeyword || undefined,
        category: category || undefined,
      })
      .then((data) => {
        setPosts(data.content)
        setTotalPages(data.totalPages)
      })
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [page, sort, debouncedKeyword, category])

  return (
    <div>
      <section className="mb-10 text-center">
        <h1 className="text-4xl font-bold text-gray-900">Discover Stories</h1>
        <p className="mt-2 text-gray-600">
          Read, learn, and share knowledge on Blog Platform
        </p>
      </section>

      {trending.length > 0 && (
        <section className="mb-10">
          <h2 className="mb-4 text-xl font-semibold text-gray-900">Trending This Week</h2>
          <div className="grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
            {trending.slice(0, 3).map((post) => (
              <PostCard key={post.id} post={post} />
            ))}
          </div>
        </section>
      )}

      <div className="mb-6 flex flex-col gap-4 sm:flex-row sm:items-end">
        <div className="flex-1">
          <Input
            placeholder="Search posts..."
            value={keyword}
            onChange={(e) => {
              setKeyword(e.target.value)
              setPage(0)
            }}
          />
        </div>
        <select
          value={category}
          onChange={(e) => {
            setCategory(e.target.value)
            setPage(0)
          }}
          className="rounded-lg border border-gray-300 px-3 py-2 text-sm"
        >
          <option value="">All categories</option>
          {categories.map((c) => (
            <option key={c.id} value={c.slug}>
              {c.name}
            </option>
          ))}
        </select>
        <select
          value={sort}
          onChange={(e) => {
            setSort(e.target.value)
            setPage(0)
          }}
          className="rounded-lg border border-gray-300 px-3 py-2 text-sm"
        >
          <option value="createdAt,desc">Newest</option>
          <option value="viewCount,desc">Most viewed</option>
          <option value="likeCount,desc">Most liked</option>
        </select>
      </div>

      <PostList posts={posts} loading={loading} />

      <div className="mt-8">
        <Pagination page={page} totalPages={totalPages} onPageChange={setPage} />
      </div>
    </div>
  )
}
