import { useEffect, useState } from 'react'
import { adminApi } from '../../api/adminApi'
import PostCard from '../../components/post/PostCard'
import Spinner from '../../components/common/Spinner'

export default function AdminDashboard() {
  const [stats, setStats] = useState(null)
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    adminApi
      .getDashboard()
      .then(setStats)
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  const cards = [
    { label: 'Total Users', value: stats.totalUsers },
    { label: 'Total Posts', value: stats.totalPosts },
    { label: 'Total Comments', value: stats.totalComments },
    { label: 'Total Views', value: stats.totalViews?.toLocaleString() },
    { label: 'New Users (Month)', value: stats.newUsersThisMonth },
  ]

  return (
    <div>
      <h1 className="text-2xl font-bold text-gray-900">Admin Dashboard</h1>
      <p className="text-sm text-gray-500">Platform overview and statistics</p>

      <div className="mt-6 grid gap-4 sm:grid-cols-2 lg:grid-cols-3">
        {cards.map((card) => (
          <div
            key={card.label}
            className="rounded-xl border border-gray-200 bg-white p-5 shadow-sm"
          >
            <p className="text-sm text-gray-500">{card.label}</p>
            <p className="mt-1 text-3xl font-bold text-gray-900">{card.value}</p>
          </div>
        ))}
      </div>

      {stats.postsByStatus && (
        <div className="mt-6 rounded-xl border border-gray-200 bg-white p-5">
          <h2 className="font-semibold text-gray-900">Posts by Status</h2>
          <div className="mt-3 flex gap-6">
            {Object.entries(stats.postsByStatus).map(([status, count]) => (
              <div key={status}>
                <span className="text-sm text-gray-500">{status}</span>
                <p className="text-xl font-bold">{count}</p>
              </div>
            ))}
          </div>
        </div>
      )}

      {stats.topPosts?.length > 0 && (
        <section className="mt-8">
          <h2 className="mb-4 text-lg font-semibold text-gray-900">Top Posts</h2>
          <div className="grid gap-4 sm:grid-cols-2">
            {stats.topPosts.map((post) => (
              <PostCard key={post.id} post={post} />
            ))}
          </div>
        </section>
      )}
    </div>
  )
}
