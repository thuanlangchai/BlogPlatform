# MockAPI Import Guide

Các file JSON trong thư mục này dùng để import vào [MockAPI.io](https://mockapi.io) cho Phase 1 (học Frontend).

## Tài nguyên MockAPI

Tạo project trên MockAPI và import các resource sau:

| Resource | File | Records |
|----------|------|---------|
| `users` | `users.json` | 8 |
| `posts` | `posts.json` | 20 |
| `categories` | `categories.json` | 6 |
| `tags` | `tags.json` | 15 |
| `comments` | `comments.json` | 30 |
| `bookmarks` | `bookmarks.json` | 12 |
| `notifications` | `notifications.json` | 10 |

## Cấu hình Frontend

1. Copy `.env.example` thành `.env`
2. Đặt `VITE_API_URL` = `https://<project-id>.mockapi.io/api/v1`
3. Chạy `npm run dev`

## Tài khoản demo

Tất cả user dùng mật khẩu demo: `Password1!` (hash BCrypt giả trong JSON).

| Email | Role |
|-------|------|
| john.admin@blog.com | ADMIN |
| sarah.admin@blog.com | ADMIN |
| mike.author@blog.com | AUTHOR |
| lisa.author@blog.com | AUTHOR |
| david.author@blog.com | AUTHOR |
| emma.user@blog.com | USER |
| james.user@blog.com | USER |
| sofia.user@blog.com | USER (chưa verify) |

## Lưu ý MockAPI vs Spring Boot

MockAPI trả về mảng/object trực tiếp; Spring Boot bọc trong `ApiResponse`. Frontend đã xử lý cả hai qua `unwrapResponse()` trong `axiosClient`.

Auth endpoints (`/auth/login`, `/auth/register`, ...) cần custom rules trên MockAPI hoặc chuyển sang Spring Boot Phase 2. Khi backend sẵn sàng, chỉ cần đổi `VITE_API_URL` sang `http://localhost:8080/api/v1`.
