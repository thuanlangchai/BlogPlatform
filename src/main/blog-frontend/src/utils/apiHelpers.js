export function unwrapResponse(responseData) {
  if (
    responseData &&
    typeof responseData === 'object' &&
    'status' in responseData &&
    'data' in responseData
  ) {
    return responseData.data;
  }
  return responseData;
}

export function buildPageResponse(items, params = {}) {
  const page = Number(params.page ?? 0);
  const size = Number(params.size ?? 10);
  const sort = params.sort ?? 'createdAt,desc';

  let sorted = [...items];
  const [sortField, sortDir] = sort.split(',');
  sorted.sort((a, b) => {
    const aVal = a[sortField] ?? a[sortField.replace(/([A-Z])/g, '_$1').toLowerCase()];
    const bVal = b[sortField] ?? b[sortField.replace(/([A-Z])/g, '_$1').toLowerCase()];
    if (aVal === bVal) return 0;
    if (sortDir === 'asc') return aVal > bVal ? 1 : -1;
    return aVal < bVal ? 1 : -1;
  });

  const start = page * size;
  const content = sorted.slice(start, start + size);
  const totalElements = sorted.length;
  const totalPages = Math.ceil(totalElements / size) || 1;

  return { content, page, size, totalElements, totalPages, sort };
}

export function slugify(text) {
  return text
    .toLowerCase()
    .normalize('NFD')
    .replace(/[\u0300-\u036f]/g, '')
    .replace(/[^a-z0-9]+/g, '-')
    .replace(/(^-|-$)/g, '');
}
