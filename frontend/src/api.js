const API = '/api'

async function handle(res) {
  if (!res.ok) {
    let msg = 'Request failed'
    try {
      const data = await res.json()
      msg = data.error || msg
    } catch { /* ignore */ }
    throw new Error(msg)
  }
  if (res.status === 204) return null
  return res.json()
}

/** Ask the three models to explain a topic. */
export function ask(topic, level) {
  return fetch(`${API}/explanations`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ topic, level })
  }).then(handle)
}

/** Ask a follow-up question about a summary. */
export function followUp(topic, summary, question) {
  return fetch(`${API}/followup`, {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ topic, summary, question })
  }).then(handle)
}

export function getHistory() {
  return fetch(`${API}/history`).then(handle)
}

export function getHistoryItem(id) {
  return fetch(`${API}/history/${id}`).then(handle)
}

export function deleteHistoryItem(id) {
  return fetch(`${API}/history/${id}`, { method: 'DELETE' }).then(handle)
}

export function getHealth() {
  return fetch(`${API}/health`).then(handle)
}
