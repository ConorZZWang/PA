import type { CalendarEvent } from '../types'
import { getLondonDate } from '../utils/date'

interface AgendaProps {
    events: CalendarEvent[]
    selectedDate: string
}

function Agenda({ events, selectedDate }: AgendaProps) {

    const dailyEvents = events.filter(event =>
        getLondonDate(new Date(event.startTime))
        === selectedDate
    )

    return (
        <aside className="agenda">

            <h2>Daily agenda</h2>

            <p>{selectedDate}</p>

            {dailyEvents.length === 0 && (
                <p>No events scheduled.</p>
            )}

            {dailyEvents.map(event => (
                <div
                    key={event.id}
                    className={`calendar-event ${
                        event.category.toLowerCase()
                    }`}
                >
                    <strong>{event.title}</strong>

                    <p>
                        {event.timeTbc
                            ? 'Time TBC'
                            : new Date(event.startTime)
                                .toLocaleTimeString('en-GB', {
                                    hour: '2-digit',
                                    minute: '2-digit',
                                    timeZone: 'Europe/London'
                                })
                        }
                    </p>
                </div>
            ))}
        </aside>
    )
}

export default Agenda