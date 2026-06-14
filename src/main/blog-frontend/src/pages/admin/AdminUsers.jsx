import { useEffect, useState } from 'react'
import { adminApi } from '../../api/adminApi'
import Button from '../../components/common/Button'
import Spinner from '../../components/common/Spinner'
import { ROLES } from '../../utils/roles'

export default function AdminUsers() {
  const [users, setUsers] = useState([])
  const [loading, setLoading] = useState(true)

  const loadUsers = () => {
    setLoading(true)
    adminApi
      .getUsers()
      .then(setUsers)
      .catch(console.error)
      .finally(() => setLoading(false))
  }

  useEffect(() => {
    loadUsers()
  }, [])

  const handleLock = async (id) => {
    await adminApi.lockUser(id)
    loadUsers()
  }

  const handleUnlock = async (id) => {
    await adminApi.unlockUser(id)
    loadUsers()
  }

  const handleToggleAuthor = async (user) => {
    const hasAuthor = user.roles.includes(ROLES.AUTHOR)
    const newRoles = hasAuthor
      ? user.roles.filter((r) => r !== ROLES.AUTHOR)
      : [...user.roles, ROLES.AUTHOR]
    await adminApi.assignRoles(user.id, newRoles)
    loadUsers()
  }

  if (loading) {
    return (
      <div className="flex justify-center py-20">
        <Spinner size="lg" />
      </div>
    )
  }

  return (
    <div>
      <h1 className="text-2xl font-bold text-gray-900">User Management</h1>
      <p className="text-sm text-gray-500">Lock accounts and assign AUTHOR role</p>

      <div className="mt-6 overflow-x-auto rounded-xl border border-gray-200 bg-white">
        <table className="w-full text-left text-sm">
          <thead className="border-b bg-gray-50 text-xs uppercase text-gray-500">
            <tr>
              <th className="px-4 py-3">User</th>
              <th className="px-4 py-3">Email</th>
              <th className="px-4 py-3">Roles</th>
              <th className="px-4 py-3">Status</th>
              <th className="px-4 py-3">Actions</th>
            </tr>
          </thead>
          <tbody>
            {users.map((user) => (
              <tr key={user.id} className="border-b last:border-0">
                <td className="px-4 py-3">
                  <div className="flex items-center gap-2">
                    <img
                      src={user.avatarUrl}
                      alt=""
                      className="h-8 w-8 rounded-full"
                    />
                    <span className="font-medium">{user.fullName || user.username}</span>
                  </div>
                </td>
                <td className="px-4 py-3 text-gray-500">{user.email}</td>
                <td className="px-4 py-3">
                  <div className="flex flex-wrap gap-1">
                    {user.roles.map((role) => (
                      <span
                        key={role}
                        className="rounded bg-gray-100 px-2 py-0.5 text-xs"
                      >
                        {role}
                      </span>
                    ))}
                  </div>
                </td>
                <td className="px-4 py-3">
                  <span
                    className={`rounded-full px-2 py-0.5 text-xs font-medium ${
                      user.status === 'ACTIVE'
                        ? 'bg-green-100 text-green-700'
                        : user.status === 'LOCKED'
                          ? 'bg-red-100 text-red-700'
                          : 'bg-yellow-100 text-yellow-700'
                    }`}
                  >
                    {user.status}
                  </span>
                </td>
                <td className="px-4 py-3">
                  <div className="flex flex-wrap gap-2">
                    {!user.roles.includes(ROLES.ADMIN) && (
                      <>
                        {user.status === 'LOCKED' ? (
                          <Button
                            variant="ghost"
                            size="sm"
                            onClick={() => handleUnlock(user.id)}
                          >
                            Unlock
                          </Button>
                        ) : (
                          <Button
                            variant="ghost"
                            size="sm"
                            onClick={() => handleLock(user.id)}
                            className="text-red-600"
                          >
                            Lock
                          </Button>
                        )}
                        <Button
                          variant="ghost"
                          size="sm"
                          onClick={() => handleToggleAuthor(user)}
                        >
                          {user.roles.includes(ROLES.AUTHOR)
                            ? 'Revoke Author'
                            : 'Grant Author'}
                        </Button>
                      </>
                    )}
                  </div>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </div>
    </div>
  )
}
