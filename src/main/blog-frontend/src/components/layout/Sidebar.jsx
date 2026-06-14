import { Link } from 'react-router-dom';
import { useAuth } from '../../hooks/useAuth';

export default function Sidebar() {
  const { isAuthor, isAdmin } = useAuth();

  return (
    <aside className="hidden w-64 shrink-0 lg:block">
      <div className="sticky top-20 space-y-6">
        <div className="rounded-xl border border-gray-200 bg-white p-4">
          <h3 className="mb-3 text-sm font-semibold uppercase tracking-wide text-gray-500">
            Khám phá
          </h3>
          <ul className="space-y-2 text-sm">
            <li>
              <Link to="/" className="text-gray-700 hover:text-primary-600">
                Bài viết mới nhất
              </Link>
            </li>
            {isAuthor && (
              <li>
                <Link to="/author/posts/new" className="text-gray-700 hover:text-primary-600">
                  Viết bài mới
                </Link>
              </li>
            )}
            {isAdmin && (
              <li>
                <Link to="/admin/users" className="text-gray-700 hover:text-primary-600">
                  Quản lý người dùng
                </Link>
              </li>
            )}
          </ul>
        </div>
      </div>
    </aside>
  );
}
