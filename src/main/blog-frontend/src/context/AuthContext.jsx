import { createContext, useCallback, useContext, useEffect, useMemo, useState } from 'react'
import { authApi } from '../api/authApi'
import { tokenStorage } from '../utils/tokenStorage'
import { hasAnyRole, isAdmin, isAuthor, ROLES } from '../utils/roles'

const AuthContext = createContext(null)

export function AuthProvider({ children }) {
  const [user, setUser] = useState(() => tokenStorage.getUser())
  const [loading, setLoading] = useState(true)

  useEffect(() => {
    const stored = tokenStorage.getUser()
    setUser(stored)
    setLoading(false)
  }, [])

  const login = useCallback(async (credentials) => {
    const result = await authApi.login(credentials)
    setUser(result.user)
    return result
  }, [])

  const register = useCallback(async (data) => {
    return authApi.register(data)
  }, [])

  const logout = useCallback(async () => {
    await authApi.logout()
    setUser(null)
  }, [])

  const updateUser = useCallback((updated) => {
    tokenStorage.setUser(updated)
    setUser(updated)
  }, [])

  const value = useMemo(
    () => ({
      user,
      loading,
      isAuthenticated: !!user,
      isAuthor: isAuthor(user),
      isAdmin: isAdmin(user),
      hasRole: (role) => hasAnyRole(user, [role]),
      login,
      register,
      logout,
      updateUser,
      ROLES,
    }),
    [user, loading, login, register, logout, updateUser],
  )

  return <AuthContext.Provider value={value}>{children}</AuthContext.Provider>
}

export function useAuth() {
  const ctx = useContext(AuthContext)
  if (!ctx) throw new Error('useAuth must be used within AuthProvider')
  return ctx
}
