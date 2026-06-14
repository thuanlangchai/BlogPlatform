import PostCard from './PostCard'
import Spinner from '../common/Spinner'

export default function PostList({ posts, loading }) {
  if (loading) {
    return (
      <div className="flex justify-center py-12">
        <Spinner size="lg" />
      </div>
    )
  }

  if (!posts?.length) {
    return (
      <p className="py-12 text-center text-gray-500">No posts found.</p>
    )
  }

  return (
    <div className="grid gap-6 sm:grid-cols-2 lg:grid-cols-3">
      {posts.map((post) => (
        <PostCard key={post.id} post={post} />
      ))}
    </div>
  )
}
