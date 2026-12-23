/**
 * 通用格式化工具。
 */

/** 日期时间：yyyy-MM-dd HH:mm */
export function formatDateTime(val) {
  if (!val) return '—'
  const d = new Date(String(val).replace(' ', 'T'))
  if (isNaN(d.getTime())) return String(val)
  const p = (n) => String(n).padStart(2, '0')
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())} ${p(d.getHours())}:${p(d.getMinutes())}`
}

/** 日期：yyyy-MM-dd */
export function formatDate(val) {
  if (!val) return '—'
  const d = new Date(String(val).replace(' ', 'T'))
  if (isNaN(d.getTime())) return String(val)
  const p = (n) => String(n).padStart(2, '0')
  return `${d.getFullYear()}-${p(d.getMonth() + 1)}-${p(d.getDate())}`
}

/** 相对时间：刚刚 / x分钟前 / x小时前 / x天前 / 日期 */
export function fromNow(val) {
  if (!val) return ''
  const d = new Date(String(val).replace(' ', 'T'))
  if (isNaN(d.getTime())) return String(val)
  const diff = Date.now() - d.getTime()
  const m = 60 * 1000
  const h = 60 * m
  const day = 24 * h
  if (diff < m) return '刚刚'
  if (diff < h) return Math.floor(diff / m) + ' 分钟前'
  if (diff < day) return Math.floor(diff / h) + ' 小时前'
  if (diff < 7 * day) return Math.floor(diff / day) + ' 天前'
  return formatDate(val)
}

/** 价格：保留两位小数，前缀 ¥ */
export function formatPrice(val) {
  if (val === null || val === undefined || val === '') return '—'
  const n = Number(val)
  if (isNaN(n)) return String(val)
  return n.toFixed(2)
}

/** 取文本首字（用于头像/占位图） */
export function firstChar(text) {
  if (!text) return '文'
  return String(text).trim().charAt(0)
}

/** 截断文本 */
export function truncate(text, len = 60) {
  if (!text) return ''
  const s = String(text)
  return s.length > len ? s.slice(0, len) + '…' : s
}

/** 安全解析 JSON 快照 */
export function parseJson(val) {
  if (!val) return null
  if (typeof val === 'object') return val
  try {
    return JSON.parse(val)
  } catch (e) {
    return null
  }
}
