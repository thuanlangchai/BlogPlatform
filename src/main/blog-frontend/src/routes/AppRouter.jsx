import { BrowserRouter, Routes, Route, Navigate } from 'react-router-dom'
import { AuthProvider } from '../context/AuthContext'
import MainLayout from '../components/layout/MainLayout'
import AdminLayout from '../components/layout/AdminLayout'
import ProtectedRoute from './ProtectedRoute'
import RoleRoute from './RoleRoute'
import { ROLES } from '../utils/roles'

import HomePage from '../pages/HomePage'
import PostDetailPage from '../pages/PostDetailPage'
import LoginPage from '../pages/LoginPage'
import RegisterPage from '../pages/RegisterPage'
import ProfilePage from '../pages/ProfilePage'
import BookmarksPage from '../pages/BookmarksPage'
import AuthorDashboard from '../pages/AuthorDashboard'
import PostEditorPage from '../pages/PostEditorPage'
import AdminDashboard from '../pages/admin/AdminDashboard'
import AdminUsers from '../pages/admin/AdminUsers'
import AdminPosts from '../pages/admin/AdminPosts'

export default function AppRouter() {
  return (
    <BrowserRouter>
      <AuthProvider>
        <Routes>
          <Route element={<MainLayout />}>
            <Route index element={<HomePage />} />
            <Route path="posts/:slug" element={<PostDetailPage />} />
            <Route path="login" element={<LoginPage />} />
            <Route path="register" element={<RegisterPage />} />
            <Route
              path="profile"
              element={
                <ProtectedRoute>
                  <ProfilePage />
                </ProtectedRoute>
              }
            />
            <Route
              path="bookmarks"
              element={
                <ProtectedRoute>
                  <BookmarksPage />
                </ProtectedRoute>
              }
            />
            <Route
              path="author/posts"
              element={
                <RoleRoute roles={[ROLES.AUTHOR, ROLES.ADMIN]}>
                  <AuthorDashboard />
                </RoleRoute>
              }
            />
            <Route
              path="author/posts/new"
              element={
                <RoleRoute roles={[ROLES.AUTHOR, ROLES.ADMIN]}>
                  <PostEditorPage />
                </RoleRoute>
              }
            />
            <Route
              path="author/posts/:id/edit"
              element={
                <RoleRoute roles={[ROLES.AUTHOR, ROLES.ADMIN]}>
                  <PostEditorPage />
                </RoleRoute>
              }
            />
          </Route>

          <Route
            path="admin"
            element={
              <RoleRoute roles={[ROLES.ADMIN]}>
                <AdminLayout />
              </RoleRoute>
            }
          >
            <Route index element={<AdminDashboard />} />
            <Route path="users" element={<AdminUsers />} />
            <Route path="posts" element={<AdminPosts />} />
          </Route>

          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </AuthProvider>
    </BrowserRouter>
  )
}
