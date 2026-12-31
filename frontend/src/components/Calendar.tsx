import { useState } from 'react'
import type { Match } from '../types'
import type { CalendarEvent } from '../types'
import { getLondonDate } from '../utils/date'
import { useMemo } from 'react'
interface CalendarProps {
    events: CalendarEvent[]
    currentMonth: Date
    onMonthChange: (month: Date) => void
    selectedDate: string
    onSelectDate: (date: string) => void
}

function Calendar({
    events,
    currentMonth,
    onMonthChange,
    selectedDate,
    onSelectDate
}: CalendarProps) {

    const year = currentMonth.getUTCFullYear()
    const month = currentMonth.getUTCMonth()

    const firstDay = new Date(Date.UTC(year, month, 1))

    const daysInMonth =
        new Date(Date.UTC(year, month + 1, 0)).getUTCDate()

    const offset = (firstDay.getUTCDay() + 6) % 7

    function changeMonth(amount: number) {
        onMonthChange(
            new Date(Date.UTC(year, month + amount, 1))
        )
    }

    const eventsByDate = useMemo(() => {

        const grouped = new Map<string, CalendarEvent[]>()

        for (const event of events) {

            const date = getLondonDate(
                new Date(event.startTime)
            )

            if (!grouped.has(date)) {
                grouped.set(date, [])
            }

            grouped.get(date)!.push(event)
        }

        return grouped

    }, [events])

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

                    const dailyEvents = eventsByDate.get(dateKey) ?? []
                    return (
                        <div
                            className={`calendar-day ${
                                selectedDate === dateKey ? 'selected' : ''
                            }`}
                            key={day}
                        >
                            <button
                                className="day-number"
                                onClick={() => onSelectDate(dateKey)}
                            >
                                {day}
                            </button>

                            {dailyEvents.map(event => (
                                <div
                                    className={`calendar-event ${event.category.toLowerCase()}`}
                                    key={event.id}
                                >
                                    <strong>{event.title}</strong>

                                    <small>
                                        {event.timeTbc
                                            ? 'Time TBC'
                                            : new Date(event.startTime)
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