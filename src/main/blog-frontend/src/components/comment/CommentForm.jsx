import { useState } from 'react';
import Textarea from '../common/Textarea';
import Button from '../common/Button';
import Alert from '../common/Alert';

export default function CommentForm({ onSubmit, disabled = false }) {
  const [content, setContent] = useState('');
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState('');

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (!content.trim()) return;
    setLoading(true);
    setError('');
    try {
      await onSubmit({ content: content.trim() });
      setContent('');
    } catch (err) {
      setError(err.response?.data?.message || 'Gửi bình luận thất bại');
    } finally {
      setLoading(false);
    }
  };

  if (disabled) {
    return (
      <Alert type="info">Đăng nhập để bình luận bài viết này.</Alert>
    );
  }

  return (
    <form onSubmit={handleSubmit} className="space-y-3">
      {error && <Alert type="error">{error}</Alert>}
      <Textarea
        placeholder="Viết bình luận của bạn..."
        value={content}
        onChange={(e) => setContent(e.target.value)}
        rows={3}
        required
      />
      <Button type="submit" size="sm" loading={loading}>
        Gửi bình luận
      </Button>
    </form>
  );
}
