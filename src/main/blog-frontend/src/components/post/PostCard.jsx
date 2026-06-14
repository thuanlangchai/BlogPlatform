import { Link } from 'react-router-dom'
import { formatDate } from '../../utils/formatDate'

export default function PostCard({ post }) {
  return (
    <article className="group overflow-hidden rounded-xl border border-gray-200 bg-white shadow-sm transition-shadow hover:shadow-md">
      <Link to={`/posts/${post.slug}`}>
        <img
          src={post.thumbnailUrl}
          alt=""
          className="h-48 w-full object-cover transition-transform group-hover:scale-[1.02]"
        />
      </Link>
      <div className="p-5">
        {post.category && (
          <span className="text-xs font-semibold uppercase tracking-wide text-primary-600">
            {post.category.name}
          </span>
        )}
        <Link to={`/posts/${post.slug}`}>
          <h2 className="mt-1 text-lg font-semibold text-gray-900 group-hover:text-primary-600">
            {post.title}
          </h2>
        </Link>
        <p className="mt-2 line-clamp-2 text-sm text-gray-600">{post.excerpt}</p>
        <div className="mt-4 flex items-center justify-between text-xs text-gray-500">
          <div className="flex items-center gap-2">
            {post.author?.avatarUrl && (
              <img
                src={post.author.avatarUrl}
                alt=""
                className="h-6 w-6 rounded-full"
              />
            )}
            <span>{post.author?.fullName || post.author?.username}</span>
          </div>
          <div className="flex items-center gap-3">
            <span>{formatDate(post.publishedAt || post.createdAt)}</span>
            <span>{post.viewCount?.toLocaleString()} views</span>
            <span>{post.likeCount} likes</span>
          </div>
        </div>
      </div>
    </article>
  )
}
