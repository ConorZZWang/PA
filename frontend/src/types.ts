export interface Match {
    id: number
    homeTeam: string
    awayTeam: string
    kickOff: string
    competition: string
    status: string
}

export interface F1Session {
    id: number
    sessionName: string
    country: string
    circuit: string
    startTime: string
    endTime: string | null
}

export type Category = 'FOOTBALL' | 'F1'

export interface CalendarEvent {
    id: string
    title: string
    category: Category
    startTime: string
    timeTbc?: boolean
}