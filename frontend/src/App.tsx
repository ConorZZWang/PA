import { useEffect, useState } from 'react'
import type { Match } from './types'
import Calendar from './components/Calendar'
function App() {

    const [matches, setMatches] = useState<Match[]>([])

    useEffect(() => {
        fetch('/api/football/stored')
            .then(response => response.json())
            .then(data => setMatches(data))
            .catch(error => console.error(error))
    }, [])

    return (
      <main>
          <h1>Personal Assistant</h1>
          <Calendar matches={matches} />
      </main>
    )
}

export default App