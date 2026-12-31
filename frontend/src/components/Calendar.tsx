import { useState } from 'react'
import type { Match } from '../types'

interface CalendarProps {
    matches: Match[]
}

function getLondonDate(date: Date): string {
    const parts = new Intl.DateTimeFormat('en-GB', {
        timeZone: 'Europe/London',
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
    }).formatToParts(date)

    const year = parts.find(p => p.type === 'year')?.value
    const month = parts.find(p => p.type === 'month')?.value
    const day = parts.find(p => p.type === 'day')?.value

    return `${year}-${month}-${day}`
}

function Calendar({ matches }: CalendarProps) {

    const [currentMonth, setCurrentMonth] = useState(
        () => new Date(
            getLondonDate(new Date()).slice(0, 7)
            + '-01T00:00:00Z'
        )
    )

    const year = currentMonth.getUTCFullYear()
    const month = currentMonth.getUTCMonth()

    const firstDay = new Date(Date.UTC(year, month, 1))

    const daysInMonth =
        new Date(Date.UTC(year, month + 1, 0)).getUTCDate()

    const offset = (firstDay.getUTCDay() + 6) % 7

    function changeMonth(amount: number) {
        setCurrentMonth(
            new Date(Date.UTC(year, month + amount, 1))
        )
    }

    return (
        <section className="calendar">

            <header className="calendar-header">
                <button onClick={() => changeMonth(-1)}>
                    Previous
                </button>

                <h2>
                    {currentMonth.toLocaleDateString('en-GB', {
                        month: 'long',
                        year: 'numeric',
                        timeZone: 'UTC'
                    })}
                </h2>

                <button onClick={() => changeMonth(1)}>
                    Next
                </button>
            </header>

            <div className="calendar-grid">

                {['Mon', 'Tue', 'Wed', 'Thu', 'Fri', 'Sat', 'Sun']
                    .map(day => (
                        <div className="weekday" key={day}>
                            {day}
                        </div>
                    ))}

                {Array.from({ length: offset }, (_, i) => (
                    <div className="empty-cell" key={`empty-${i}`} />
                ))}

                {Array.from({ length: daysInMonth }, (_, i) => {

                    const day = i + 1

                    const dateKey = new Date(
                        Date.UTC(year, month, day)
                    ).toISOString().slice(0, 10)

                    const dailyMatches = matches.filter(match =>
                        getLondonDate(new Date(match.kickOff))
                        === dateKey
                    )

                    return (
                        <div className="calendar-day" key={day}>
                            <span>{day}</span>

                            {dailyMatches.map(match => (
                                <div className="match" key={match.id}>
                                    <strong>
                                        {match.homeTeam} vs {match.awayTeam}
                                    </strong>

                                    <small>
                                        {match.status === 'SCHEDULED'
                                            ? 'Time TBC'
                                            : new Date(match.kickOff)
                                                .toLocaleTimeString('en-GB', {
                                                    hour: '2-digit',
                                                    minute: '2-digit',
                                                    timeZone: 'Europe/London'
                                                })
                                        }
                                    </small>
                                </div>
                            ))}
                        </div>
                    )
                })}
            </div>
        </section>
    )
}

export default Calendar