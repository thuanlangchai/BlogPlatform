import { useState } from 'react'
import { timeAgo } from '../../utils/formatDate'
import { useAuth } from '../../context/AuthContext'
import { commentApi } from '../../api/commentApi'
import Button from '../common/Button'
import Textarea from '../common/Textarea'

function CommentItem({ comment, postId, onReply }) {
  const [showReply, setShowReply] = useState(false)
  const [replyText, setReplyText] = useState('')
  const [submitting, setSubmitting] = useState(false)
  const { isAuthenticated } = useAuth()

  const handleReply = async (e) => {
    e.preventDefault()
    if (!replyText.trim()) return
    setSubmitting(true)
    try {
      await commentApi.create(postId, { content: replyText, parentId: comment.id })
      setReplyText('')
      setShowReply(false)
      onReply?.()
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <div className="border-l-2 border-gray-100 pl-4">
      <div className="flex items-start gap-3">
        <img
          src={comment.author?.avatarUrl}
          alt=""
          className="h-8 w-8 rounded-full object-cover"
        />
        <div className="flex-1">
          <div className="flex items-center gap-2">
            <span className="text-sm font-medium text-gray-900">
              {comment.author?.fullName || comment.author?.username}
            </span>
            <span className="text-xs text-gray-400">{timeAgo(comment.createdAt)}</span>
          </div>
          <p className="mt-1 text-sm text-gray-700">{comment.content}</p>
          {isAuthenticated && (
            <button
              type="button"
              onClick={() => setShowReply(!showReply)}
              className="mt-1 text-xs text-primary-600 hover:underline"
            >
              Reply
            </button>
          )}
          {showReply && (
            <form onSubmit={handleReply} className="mt-2 space-y-2">
              <Textarea
                value={replyText}
                onChange={(e) => setReplyText(e.target.value)}
                rows={2}
                placeholder="Write a reply..."
              />
              <Button type="submit" size="sm" loading={submitting}>
                Reply
              </Button>
            </form>
          )}
          {comment.replies?.length > 0 && (
            <div className="mt-3 space-y-3">
              {comment.replies.map((reply) => (
                <CommentItem
                  key={reply.id}
                  comment={reply}
                  postId={postId}
                  onReply={onReply}
                />
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  )
}

export default function CommentList({ comments, postId, onCommentAdded }) {
  const { isAuthenticated } = useAuth()
  const [content, setContent] = useState('')
  const [submitting, setSubmitting] = useState(false)

  const handleSubmit = async (e) => {
    e.preventDefault()
    if (!content.trim()) return
    setSubmitting(true)
    try {
      await commentApi.create(postId, { content })
      setContent('')
      onCommentAdded?.()
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <section className="mt-10">
      <h3 className="text-lg font-semibold text-gray-900">
        Comments ({comments?.length || 0})
      </h3>

      {isAuthenticated ? (
        <form onSubmit={handleSubmit} className="mt-4 space-y-3">
          <Textarea
            value={content}
            onChange={(e) => setContent(e.target.value)}
            placeholder="Share your thoughts..."
            rows={3}
          />
          <Button type="submit" size="sm" loading={submitting}>
            Post Comment
          </Button>
        </form>
      ) : (
        <p className="mt-4 text-sm text-gray-500">
          <a href="/login" className="text-primary-600 hover:underline">
            Login
          </a>{' '}
          to leave a comment.
        </p>
      )}

      <div className="mt-6 space-y-5">
        {comments?.map((comment) => (
          <CommentItem
            key={comment.id}
            comment={comment}
            postId={postId}
            onReply={onCommentAdded}
          />
        ))}
      </div>
    </section>
  )
}
