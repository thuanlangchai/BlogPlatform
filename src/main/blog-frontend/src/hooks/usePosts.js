import { useCallback, useEffect, useState } from 'react';
import { postApi } from '../api/postApi';

export function usePosts(initialParams = {}) {
  const [posts, setPosts] = useState([]);
  const [pagination, setPagination] = useState(null);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState(null);
  const [params, setParams] = useState(initialParams);

  const fetchPosts = useCallback(async () => {
    setLoading(true);
    setError(null);
    try {
      const { data } = await postApi.getPosts(params);
      if (data.content) {
        setPosts(data.content);
        setPagination(data);
      } else if (Array.isArray(data)) {
        setPosts(data);
        setPagination(null);
      } else {
        setPosts([]);
      }
    } catch (err) {
      setError(err.response?.data?.message || err.message || 'Failed to load posts');
      setPosts([]);
    } finally {
      setLoading(false);
    }
  }, [params]);

  useEffect(() => {
    fetchPosts();
  }, [fetchPosts]);

  return { posts, pagination, loading, error, params, setParams, refetch: fetchPosts };
}
