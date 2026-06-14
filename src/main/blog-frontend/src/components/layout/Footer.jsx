export default function Footer() {
  return (
    <footer className="mt-auto border-t border-gray-200 bg-white py-8">
      <div className="mx-auto max-w-6xl px-4 text-center text-sm text-gray-500">
        <p>Blog Platform — Frontend with MockAPI, Backend Spring Boot (self-built)</p>
        <p className="mt-1">© {new Date().getFullYear()} Blog Platform. Learning project.</p>
      </div>
    </footer>
  )
}
