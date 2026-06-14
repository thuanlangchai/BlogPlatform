import { useEffect, useState } from 'react'
import { userApi } from '../api/userApi'
import { useAuth } from '../context/AuthContext'
import Input from '../components/common/Input'
import Textarea from '../components/common/Textarea'
import Button from '../components/common/Button'
import Alert from '../components/common/Alert'
import Spinner from '../components/common/Spinner'

export default function ProfilePage() {
  const { user, updateUser } = useAuth()
  const [form, setForm] = useState({ fullName: '', bio: '' })
  const [notifications, setNotifications] = useState([])
  const [loading, setLoading] = useState(true)
  const [saving, setSaving] = useState(false)
  const [message, setMessage] = useState('')
  const [error, setError] = useState('')

  useEffect(() => {
    Promise.all([userApi.getMe(), userApi.getNotifications()])
      .then(([me, notifs]) => {
        setForm({ fullName: me.fullName || '', bio: me.bio || '' })
        setNotifications(notifs)
      })
      .catch(console.error)
      .finally(() => setLoading(false))
  }, [])

  const handleSave = async (e) => {
    e.preventDefault()
    setSaving(true)
    setError('')
    setMessage('')
    try {
      const updated = await userApi.updateMe(form)
      updateUser(updated)
      setMessage('Profile updated successfully')
    } catch {
      setError('Failed to update profile')
    } finally {
      setSaving(false)
    }
  }

  const handleMarkRead = async (id) => {
    await userApi.markNotificationRead(id)
    setNotifications((prev) =>
      prev.map((n) => (n.id === id ? { ...n, isRead: true } : n)),
    )
  }

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  return (
    <div className="mx-auto max-w-2xl space-y-8">
      <section>
        <h1 className="text-2xl font-bold text-gray-900">Profile</h1>
        <div className="mt-4 flex items-center gap-4">
          <img src={user.avatarUrl} alt="" className="h-16 w-16 rounded-full" />
          <div>
            <p className="font-medium text-gray-900">@{user.username}</p>
            <p className="text-sm text-gray-500">{user.email}</p>
            <p className="text-xs text-gray-400">
              Roles: {user.roles?.join(', ')}
            </p>
          </div>
        </div>
      </section>

      <section>
        <h2 className="text-lg font-semibold text-gray-900">Edit Profile</h2>
        {message && <Alert type="success" className="mt-3">{message}</Alert>}
        {error && <Alert type="error" className="mt-3">{error}</Alert>}
        <form onSubmit={handleSave} className="mt-4 space-y-4">
          <Input
            label="Full name"
            value={form.fullName}
            onChange={(e) => setForm({ ...form, fullName: e.target.value })}
          />
          <Textarea
            label="Bio"
            value={form.bio}
            onChange={(e) => setForm({ ...form, bio: e.target.value })}
            rows={4}
          />
          <Button type="submit" loading={saving}>
            Save changes
          </Button>
        </form>
      </section>

      <section>
        <h2 className="text-lg font-semibold text-gray-900">Notifications</h2>
        <div className="mt-4 space-y-2">
          {notifications.length === 0 ? (
            <p className="text-sm text-gray-500">No notifications</p>
          ) : (
            notifications.map((n) => (
              <div
                key={n.id}
                className={`rounded-lg border p-3 text-sm ${
                  n.isRead ? 'border-gray-100 bg-white' : 'border-primary-100 bg-primary-50'
                }`}
              >
                <p className="font-medium text-gray-900">{n.title}</p>
                <p className="text-gray-600">{n.message}</p>
                {!n.isRead && (
                  <button
                    type="button"
                    onClick={() => handleMarkRead(n.id)}
                    className="mt-1 text-xs text-primary-600 hover:underline"
                  >
                    Mark as read
                  </button>
                )}
              </div>
            ))
          )}
        </div>
      </section>
    </div>
  )
}
