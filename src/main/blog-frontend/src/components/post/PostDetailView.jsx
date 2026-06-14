import { formatDateTime } from '../../utils/formatDate';
import Badge from '../common/Badge';

export default function PostDetailView({ post, onLike, onBookmark, actionLoading }) {
  if (!post) return null;

  return (
    <article className="rounded-xl border border-gray-200 bg-white p-6 shadow-sm sm:p-8">
      <div className="mb-4 flex flex-wrap items-center gap-2">
        {post.category && <Badge variant="primary">{post.category.name}</Badge>}
        {post.tags?.map((tag) => (
          <Badge key={tag.id}>{tag.name}</Badge>
        ))}
      </div>

      <h1 className="mb-4 text-3xl font-bold text-gray-900">{post.title}</h1>

      <div className="mb-6 flex flex-wrap items-center gap-4 text-sm text-gray-500">
        <span className="font-medium text-gray-700">
          {post.author?.fullName || post.author?.username}
        </span>
        <span>{formatDateTime(post.publishedAt || post.createdAt)}</span>
        <span>{post.viewCount ?? 0} lượt xem</span>
        <span>{post.likeCount ?? 0} lượt thích</span>
        <span>{post.commentCount ?? 0} bình luận</span>
      </div>

      {post.thumbnailUrl && (
        <img
          src={post.thumbnailUrl}
          alt={post.title}
          className="mb-8 w-full rounded-lg object-cover"
        />
      )}

      <div
        className="prose prose-gray max-w-none whitespace-pre-wrap text-gray-800"
        dangerouslySetInnerHTML={{ __html: post.content?.replace(/\n/g, '<br/>') }}
      />

      <div className="mt-8 flex gap-3 border-t pt-6">
        <button
          type="button"
          disabled={actionLoading}
          onClick={onLike}
          className={`rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
            post.likedByMe
              ? 'bg-red-50 text-red-600'
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
          }`}
        >
          {post.likedByMe ? '♥ Đã thích' : '♡ Thích'}
        </button>
        <button
          type="button"
          disabled={actionLoading}
          onClick={onBookmark}
          className={`rounded-lg px-4 py-2 text-sm font-medium transition-colors ${
            post.bookmarkedByMe
              ? 'bg-primary-50 text-primary-700'
              : 'bg-gray-100 text-gray-700 hover:bg-gray-200'
          }`}
        >
          {post.bookmarkedByMe ? '★ Đã lưu' : '☆ Lưu bài'}
        </button>
      </div>
    </article>
  );
}
