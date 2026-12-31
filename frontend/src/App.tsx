import { useEffect, useMemo, useState } from 'react'
import Calendar from './components/Calendar'
import Sidebar from './components/Sidebar'
import Agenda from './components/Agenda'
import { getLondonDate } from './utils/date'


import type {
    Match,
    F1Session,
    CalendarEvent,
    Category
} from './types'

function App() {

    const [selectedDate, setSelectedDate] = useState(
        getLondonDate(new Date())
    )

    const [matches, setMatches] = useState<Match[]>([])

    const [f1Sessions, setF1Sessions] =
        useState<F1Session[]>([])

    const [categories, setCategories] =
        useState<Category[]>(['FOOTBALL', 'F1'])

    const [currentMonth, setCurrentMonth] = useState(
        () => new Date(
            getLondonDate(new Date()).slice(0, 7)
            + '-01T00:00:00Z'
        )
    )

    const year = currentMonth.getUTCFullYear()

    useEffect(() => {
        fetch('/api/football/stored')
            .then(response => {
                if (!response.ok) {
                    throw new Error('Football request failed')
                }
                return response.json()
            })
            .then(data => setMatches(data))
            .catch(error => console.error(error))
    }, [])

    useEffect(() => {

        const controller = new AbortController()

        fetch(`/api/f1/sessions?year=${year}`, {
            signal: controller.signal
        })
            .then(response => {
                if (!response.ok) {
                    throw new Error('F1 request failed')
                }
                return response.json()
            })
            .then(data => setF1Sessions(data))
            .catch(error => {
                if (!controller.signal.aborted) {
                    console.error(error)
                }
            })

        return () => controller.abort()

    }, [year])

    const events = useMemo(() => {

        const footballEvents: CalendarEvent[] =
            matches.map(match => ({
                id: `football-${match.id}`,
                title: `${match.homeTeam} vs ${match.awayTeam}`,
                category: 'FOOTBALL',
                startTime: match.kickOff,
                timeTbc: match.status === 'SCHEDULED'
            }))

        const f1Events: CalendarEvent[] =
            f1Sessions.map(session => ({
                id: `f1-${session.id}`,
                title: `${session.country} — ${session.sessionName}`,
                category: 'F1',
                startTime: session.startTime
            }))

        return [...footballEvents, ...f1Events]
            .filter(event => categories.includes(event.category))
            .sort((a, b) =>
                Date.parse(a.startTime) - Date.parse(b.startTime)
            )

    }, [matches, f1Sessions, categories])

    function toggleCategory(category: Category) {

        setCategories(previous =>
            previous.includes(category)
                ? previous.filter(item => item !== category)
                : [...previous, category]
        )
    }

    return (
        <div className="app-shell">

            <Sidebar
                categories={categories}
                onToggleCategory={toggleCategory}
            />

            <main className="workspace">

                <h1>Calendar</h1>

                <Calendar
                    events={events}
                    currentMonth={currentMonth}
                    onMonthChange={month => {
                        setCurrentMonth(month)
                        setSelectedDate(
                            month.toISOString().slice(0, 10)
                        )
                    }}
                    selectedDate={selectedDate}
                    onSelectDate={setSelectedDate}
                />

            </main>

            <Agenda
                events={events}
                selectedDate={selectedDate}
            />

        </div>
    )
}

export default App