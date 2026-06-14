# Blog Platform — Frontend

React + Vite + TailwindCSS frontend for the Blog Platform learning project.

## Tech Stack

- React 19 + Vite
- TailwindCSS v4
- React Router v7
- Axios
- MockAPI (phase 1) / Spring Boot (phase 2)

## Quick Start

```bash
npm install
npm run dev
```

Open http://localhost:5173

## Environment

Copy `.env.example` to `.env`:

```env
VITE_API_URL=https://YOUR_PROJECT_ID.mockapi.io/api/v1
VITE_USE_MOCK_AUTH=true
```

**Local mock mode** (no MockAPI required): keep `YOUR_PROJECT_ID` in the URL or set `VITE_USE_LOCAL_MOCK=true`. The app uses embedded JSON from `mock-data/`.

## Demo Accounts

| Email | Password | Role |
|-------|----------|------|
| admin@blogplatform.com | Admin@12345 | Admin |
| david@blogplatform.com | Author@12345 | Author |
| linh@example.com | User@12345 | User |

## MockAPI Setup

1. Import JSON files from `mock-data/` into [MockAPI](https://mockapi.io)
2. Update `VITE_API_URL` with your project URL
3. See `mock-data/README.md` for details

## Switch to Spring Boot

When your backend is ready:

```env
VITE_API_URL=http://localhost:8080/api/v1
VITE_USE_MOCK_AUTH=false
```

## Scripts

- `npm run dev` — development server
- `npm run build` — production build
- `npm run preview` — preview production build
