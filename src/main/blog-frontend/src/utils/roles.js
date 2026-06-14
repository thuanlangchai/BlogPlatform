export const ROLES = {
  USER: 'USER',
  AUTHOR: 'AUTHOR',
  ADMIN: 'ADMIN',
}

export function hasRole(user, role) {
  if (!user?.roles) return false
  return user.roles.includes(role)
}

export function hasAnyRole(user, roles) {
  return roles.some((role) => hasRole(user, role))
}

export function isAuthor(user) {
  return hasAnyRole(user, [ROLES.AUTHOR, ROLES.ADMIN])
}

export function isAdmin(user) {
  return hasRole(user, ROLES.ADMIN)
}

export function isAuthenticated(user) {
  return !!user
}
