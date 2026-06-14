import { useEffect, useState, useCallback } from 'react'
import { useParams, Link } from 'react-router-dom'
import { postApi } from '../api/postApi'
import { commentApi } from '../api/commentApi'
import { formatDate } from '../utils/formatDate'
import CommentList from '../components/comment/CommentList'
import Spinner from '../components/common/Spinner'
import Button from '../components/common/Button'
import { useAuth } from '../context/AuthContext'

export default function PostDetailPage() {
  const { slug } = useParams()
  const { isAuthenticated } = useAuth()
  const [post, setPost] = useState(null)
  const [comments, setComments] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const loadPost = useCallback(async () => {
    setLoading(true)
    try {
      const data = await postApi.getBySlug(slug)
      setPost(data)
      const commentData = await commentApi.getByPost(data.id)
      setComments(commentData)
    } catch {
      setError('Post not found')
    } finally {
      setLoading(false)
    }
  }, [slug])

  useEffect(() => {
    loadPost()
  }, [loadPost])

  const handleLike = async () => {
    if (!isAuthenticated) return
    const result = await postApi.like(post.id)
    setPost((prev) => ({
      ...prev,
      likedByMe: result.liked,
      likeCount: result.likeCount,
    }))
  }

  const handleBookmark = async () => {
    if (!isAuthenticated) return
    const result = await postApi.bookmark(post.id)
    setPost((prev) => ({ ...prev, bookmarkedByMe: result.bookmarked }))
  }

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  if (error || !post) {
    return (
      <div className="py-20 text-center">
        <p className="text-gray-500">{error || 'Post not found'}</p>
        <Link to="/" className="mt-4 inline-block text-primary-600 hover:underline">
          Back to home
        </Link>
      </div>
    )
  }

  return (
    <article className="mx-auto max-w-3xl">
      {post.category && (
        <span className="text-sm font-semibold uppercase text-primary-600">
          {post.category.name}
        </span>
      )}
      <h1 className="mt-2 text-4xl font-bold text-gray-900">{post.title}</h1>

      <div className="mt-4 flex items-center gap-4 text-sm text-gray-500">
        <div className="flex items-center gap-2">
          <img
            src={post.author?.avatarUrl}
            alt=""
            className="h-10 w-10 rounded-full"
          />
          <span className="font-medium text-gray-700">
            {post.author?.fullName || post.author?.username}
          </span>
        </div>
        <span>{formatDate(post.publishedAt || post.createdAt)}</span>
        <span>{post.viewCount?.toLocaleString()} views</span>
      </div>

      <img
        src={post.thumbnailUrl}
        alt=""
        className="mt-6 w-full rounded-xl object-cover"
      />

      <div className="mt-6 flex gap-3">
        <Button
          variant={post.likedByMe ? 'primary' : 'secondary'}
          size="sm"
          onClick={handleLike}
          disabled={!isAuthenticated}
        >
          {post.likedByMe ? '♥' : '♡'} {post.likeCount} Likes
        </Button>
        <Button
          variant={post.bookmarkedByMe ? 'primary' : 'secondary'}
          size="sm"
          onClick={handleBookmark}
          disabled={!isAuthenticated}
        >
          {post.bookmarkedByMe ? '★' : '☆'} Bookmark
        </Button>
      </div>

      {post.tags?.length > 0 && (
        <div className="mt-4 flex flex-wrap gap-2">
          {post.tags.map((tag) => (
            <span
              key={tag.id}
              className="rounded-full bg-gray-100 px-3 py-1 text-xs text-gray-600"
            >
              #{tag.name}
            </span>
          ))}
        </div>
      )}

      <div className="prose prose-gray mt-8 max-w-none whitespace-pre-wrap text-gray-700 leading-relaxed">
        {post.content}
      </div>

      <CommentList
        comments={comments}
        postId={post.id}
        onCommentAdded={loadPost}
      />
    </article>
  )
}
