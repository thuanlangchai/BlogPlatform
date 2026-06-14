export default function Alert({ type = 'error', children, onClose }) {
  const styles = {
    error: 'bg-red-50 text-red-800 border-red-200',
    success: 'bg-green-50 text-green-800 border-green-200',
    info: 'bg-blue-50 text-blue-800 border-blue-200',
  }

  return (
    <div className={`relative rounded-lg border px-4 py-3 text-sm ${styles[type]}`}>
      {children}
      {onClose && (
        <button
          type="button"
          onClick={onClose}
          className="absolute right-3 top-3 text-current opacity-60 hover:opacity-100"
          aria-label="Close"
        >
          ×
        </button>
      )}
    </div>
  )
}
