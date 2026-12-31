import { useEffect, useState } from 'react'
import type { Match } from './types'

function App() {

  const [matches, setMatches] = useState<Match[]>([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {

    fetch('/api/football/stored')
      .then(response => {
        if (!response.ok) {
          throw new Error('Failed to fetch matches')
        }

        return response.json()
      })
      .then(data => setMatches(data))
      .catch(error => setError(error.message))
      .finally(() => setLoading(false))

  }, [])

  return (
    <main>
      <h1>Personal Assistant</h1>
      <h2>Upcoming football matches</h2>

      {loading && <p>Loading fixtures...</p>}
      {error && <p>{error}</p>}

      {matches.map(match => (
        <div key={match.id}>
          <h3>
            {match.homeTeam} vs {match.awayTeam}
          </h3>

          <p>{match.competition}</p>

          <p>
            {new Date(match.kickOff).toLocaleString()}
          </p>
        </div>
      ))}
    </main>
  )
}

export default App