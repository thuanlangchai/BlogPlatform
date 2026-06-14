import usersData from '../../mock-data/users.json'
import postsData from '../../mock-data/posts.json'
import categoriesData from '../../mock-data/categories.json'
import tagsData from '../../mock-data/tags.json'
import commentsData from '../../mock-data/comments.json'
import bookmarksData from '../../mock-data/bookmarks.json'
import notificationsData from '../../mock-data/notifications.json'

const store = {
  users: [...usersData],
  posts: [...postsData],
  categories: [...categoriesData],
  tags: [...tagsData],
  comments: [...commentsData],
  bookmarks: [...bookmarksData],
  notifications: [...notificationsData],
  likes: [],
}

let idCounter = 1000
const nextId = () => String(++idCounter)

function paginate(items, { page = 0, size = 10, sort } = {}) {
  let sorted = [...items]
  if (sort) {
    const [field, dir] = sort.split(',')
    sorted.sort((a, b) => {
      const av = a[field] ?? ''
      const bv = b[field] ?? ''
      if (av < bv) return dir === 'asc' ? -1 : 1
      if (av > bv) return dir === 'asc' ? 1 : -1
      return 0
    })
  }
  const start = page * size
  const content = sorted.slice(start, start + size)
  return {
    content,
    page: Number(page),
    size: Number(size),
    totalElements: sorted.length,
    totalPages: Math.ceil(sorted.length / size) || 1,
    sort: sort || 'createdAt,desc',
  }
}

function findUser(id) {
  return store.users.find((u) => u.id === id)
}

function publicUser(userId) {
  const u = findUser(userId)
  if (!u) return null
  const postCount = store.posts.filter(
    (p) => p.authorId === userId && p.status === 'PUBLISHED',
  ).length
  return {
    id: u.id,
    username: u.username,
    fullName: u.fullName,
    bio: u.bio,
    avatarUrl: u.avatarUrl,
    postCount,
  }
}

function enrichPost(post, currentUserId) {
  const category = store.categories.find((c) => c.id === post.categoryId)
  const tags = (post.tagIds || [])
    .map((tid) => store.tags.find((t) => t.id === tid))
    .filter(Boolean)
  const liked = currentUserId
    ? store.likes.some((l) => l.userId === currentUserId && l.postId === post.id)
    : false
  const bookmarked = currentUserId
    ? store.bookmarks.some((b) => b.userId === currentUserId && b.postId === post.id)
    : false
  return {
    ...post,
    author: publicUser(post.authorId),
    category: category
      ? { id: category.id, name: category.name, slug: category.slug, description: category.description, postCount: category.postCount }
      : null,
    tags: tags.map((t) => ({ id: t.id, name: t.name, slug: t.slug, postCount: t.postCount })),
    likedByMe: liked,
    bookmarkedByMe: bookmarked,
  }
}

export function isLocalMockEnabled() {
  const url = import.meta.env.VITE_API_URL || ''
  return url.includes('YOUR_PROJECT_ID') || import.meta.env.VITE_USE_LOCAL_MOCK === 'true'
}

export const localMock = {
  async login({ email, password }) {
    const user = store.users.find((u) => u.email === email)
    const demoPassword = 'Password1!'
    if (!user || (user.password !== password && password !== demoPassword)) {
      throw { response: { status: 401, data: { message: 'Invalid email or password' } } }
    }
    if (user.status === 'LOCKED') {
      throw { response: { status: 403, data: { message: 'Account is locked' } } }
    }
    const { password: _, ...safeUser } = user
    return {
      accessToken: `mock.access.${user.id}`,
      refreshToken: `mock.refresh.${user.id}`,
      expiresIn: 900,
      tokenType: 'Bearer',
      user: safeUser,
    }
  },

  async register(data) {
    if (store.users.some((u) => u.email === data.email)) {
      throw { response: { status: 409, data: { message: 'Email already exists' } } }
    }
    if (store.users.some((u) => u.username === data.username)) {
      throw { response: { status: 409, data: { message: 'Username already exists' } } }
    }
    const user = {
      id: nextId(),
      username: data.username,
      email: data.email,
      password: data.password,
      fullName: data.fullName || '',
      bio: null,
      avatarUrl: `https://i.pravatar.cc/150?u=${data.username}`,
      roles: ['USER'],
      emailVerified: false,
      status: 'PENDING_VERIFICATION',
      createdAt: new Date().toISOString(),
      lastLoginAt: null,
    }
    store.users.push(user)
    return { userId: user.id, email: user.email, message: 'Registration successful' }
  },

  async getPosts(params = {}, currentUserId) {
    let items = store.posts.filter((p) => !p.deletedAt)
    if (!params.status && !params.my) {
      items = items.filter((p) => p.status === 'PUBLISHED')
    }
    if (params.my && currentUserId) {
      items = items.filter((p) => p.authorId === currentUserId)
    }
    if (params.status) items = items.filter((p) => p.status === params.status)
    if (params.category) {
      const cat = store.categories.find((c) => c.slug === params.category)
      if (cat) items = items.filter((p) => p.categoryId === cat.id)
    }
    if (params.tag) {
      const tag = store.tags.find((t) => t.slug === params.tag)
      if (tag) items = items.filter((p) => p.tagIds?.includes(tag.id))
    }
    if (params.author) items = items.filter((p) => p.authorId === params.author)
    if (params.keyword) {
      const kw = params.keyword.toLowerCase()
      items = items.filter(
        (p) => p.title.toLowerCase().includes(kw) || p.content.toLowerCase().includes(kw),
      )
    }
    const result = paginate(items, params)
    result.content = result.content.map((p) => enrichPost(p, currentUserId))
    return result
  },

  async getTrendingPosts(currentUserId) {
    const weekAgo = Date.now() - 7 * 24 * 60 * 60 * 1000
    const items = store.posts
      .filter((p) => p.status === 'PUBLISHED' && new Date(p.publishedAt) >= weekAgo)
      .sort((a, b) => b.viewCount - a.viewCount)
      .slice(0, 5)
    return items.map((p) => enrichPost(p, currentUserId))
  },

  async getPostBySlug(slug, currentUserId) {
    const post = store.posts.find((p) => p.slug === slug && !p.deletedAt)
    if (!post) throw { response: { status: 404, data: { message: 'Post not found' } } }
    post.viewCount += 1
    return enrichPost(post, currentUserId)
  },

  async getPostById(id, currentUserId) {
    const post = store.posts.find((p) => p.id === id && !p.deletedAt)
    if (!post) throw { response: { status: 404, data: { message: 'Post not found' } } }
    return enrichPost(post, currentUserId)
  },

  async createPost(data, authorId) {
    const slug = data.title
      .toLowerCase()
      .replace(/[^a-z0-9]+/g, '-')
      .replace(/(^-|-$)/g, '')
    const post = {
      id: nextId(),
      title: data.title,
      slug: `${slug}-${Date.now()}`,
      content: data.content,
      excerpt: data.excerpt || data.content.slice(0, 150),
      thumbnailUrl: data.thumbnailUrl || 'https://images.unsplash.com/photo-1499750310107-5fef28a66643?w=800',
      authorId,
      categoryId: String(data.categoryId),
      tagIds: (data.tagIds || []).map(String),
      status: data.status || 'DRAFT',
      viewCount: 0,
      likeCount: 0,
      commentCount: 0,
      publishedAt: data.status === 'PUBLISHED' ? new Date().toISOString() : null,
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
    }
    store.posts.unshift(post)
    return enrichPost(post, authorId)
  },

  async updatePost(id, data, currentUserId) {
    const idx = store.posts.findIndex((p) => p.id === id)
    if (idx === -1) throw { response: { status: 404, data: { message: 'Post not found' } } }
    const post = store.posts[idx]
    Object.assign(post, {
      ...data,
      categoryId: data.categoryId ? String(data.categoryId) : post.categoryId,
      tagIds: data.tagIds ? data.tagIds.map(String) : post.tagIds,
      updatedAt: new Date().toISOString(),
      publishedAt:
        data.status === 'PUBLISHED' && !post.publishedAt
          ? new Date().toISOString()
          : post.publishedAt,
    })
    return enrichPost(post, currentUserId)
  },

  async deletePost(id) {
    const post = store.posts.find((p) => p.id === id)
    if (!post) throw { response: { status: 404, data: { message: 'Post not found' } } }
    post.deletedAt = new Date().toISOString()
  },

  async getCategories() {
    return store.categories.filter((c) => !c.deletedAt)
  },

  async getTags() {
    return store.tags
  },

  async getComments(postId) {
    const all = store.comments.filter((c) => c.postId === postId && !c.deletedAt)
    const roots = all.filter((c) => !c.parentId)
    const mapComment = (c) => ({
      id: c.id,
      content: c.content,
      author: publicUser(c.userId),
      parentId: c.parentId,
      replies: all.filter((r) => r.parentId === c.id).map(mapComment),
      createdAt: c.createdAt,
      updatedAt: c.updatedAt,
    })
    return roots.map(mapComment)
  },

  async createComment(postId, userId, data) {
    const comment = {
      id: nextId(),
      postId,
      userId,
      parentId: data.parentId || null,
      content: data.content,
      createdAt: new Date().toISOString(),
      updatedAt: new Date().toISOString(),
    }
    store.comments.push(comment)
    const post = store.posts.find((p) => p.id === postId)
    if (post) post.commentCount += 1
    return {
      id: comment.id,
      content: comment.content,
      author: publicUser(userId),
      parentId: comment.parentId,
      replies: [],
      createdAt: comment.createdAt,
      updatedAt: comment.updatedAt,
    }
  },

  async toggleLike(postId, userId) {
    const existing = store.likes.find((l) => l.postId === postId && l.userId === userId)
    const post = store.posts.find((p) => p.id === postId)
    if (!post) throw { response: { status: 404, data: { message: 'Post not found' } } }
    if (existing) {
      store.likes = store.likes.filter((l) => l !== existing)
      post.likeCount = Math.max(0, post.likeCount - 1)
      return { liked: false, likeCount: post.likeCount }
    }
    store.likes.push({ postId, userId })
    post.likeCount += 1
    return { liked: true, likeCount: post.likeCount }
  },

  async toggleBookmark(postId, userId) {
    const existing = store.bookmarks.find((b) => b.postId === postId && b.userId === userId)
    if (existing) {
      store.bookmarks = store.bookmarks.filter((b) => b !== existing)
      return { bookmarked: false }
    }
    store.bookmarks.push({
      id: nextId(),
      postId,
      userId,
      createdAt: new Date().toISOString(),
    })
    return { bookmarked: true }
  },

  async getBookmarks(userId, params = {}) {
    const ids = store.bookmarks.filter((b) => b.userId === userId).map((b) => b.postId)
    const items = store.posts.filter((p) => ids.includes(p.id) && p.status === 'PUBLISHED')
    const result = paginate(items, params)
    result.content = result.content.map((p) => enrichPost(p, userId))
    return result
  },

  async getNotifications(userId) {
    return store.notifications.filter((n) => n.userId === userId)
  },

  async markNotificationRead(id, userId) {
    const n = store.notifications.find((x) => x.id === id && x.userId === userId)
    if (n) n.isRead = true
  },

  async getUserById(id) {
    const u = findUser(id)
    if (!u) throw { response: { status: 404, data: { message: 'User not found' } } }
    return publicUser(id)
  },

  async updateProfile(userId, data) {
    const u = findUser(userId)
    if (!u) throw { response: { status: 404, data: { message: 'User not found' } } }
    if (data.fullName !== undefined) u.fullName = data.fullName
    if (data.bio !== undefined) u.bio = data.bio
    const { password: _, ...safe } = u
    return safe
  },

  async getDashboard() {
    const published = store.posts.filter((p) => p.status === 'PUBLISHED').length
    const draft = store.posts.filter((p) => p.status === 'DRAFT').length
    return {
      totalUsers: store.users.length,
      totalPosts: store.posts.length,
      totalComments: store.comments.length,
      totalViews: store.posts.reduce((s, p) => s + p.viewCount, 0),
      newUsersThisMonth: store.users.filter((u) => {
        const d = new Date(u.createdAt)
        const now = new Date()
        return d.getMonth() === now.getMonth() && d.getFullYear() === now.getFullYear()
      }).length,
      postsByStatus: { DRAFT: draft, PUBLISHED: published },
      topPosts: store.posts
        .filter((p) => p.status === 'PUBLISHED')
        .sort((a, b) => b.viewCount - a.viewCount)
        .slice(0, 5)
        .map((p) => enrichPost(p)),
    }
  },

  async getAdminUsers() {
    return store.users.map(({ password: _, ...u }) => u)
  },

  async lockUser(id) {
    const u = findUser(id)
    if (u) u.status = 'LOCKED'
  },

  async unlockUser(id) {
    const u = findUser(id)
    if (u) u.status = 'ACTIVE'
  },

  async assignRoles(id, roles) {
    const u = findUser(id)
    if (!u) throw { response: { status: 404, data: { message: 'User not found' } } }
    u.roles = roles
    const { password: _, ...safe } = u
    return safe
  },
}
