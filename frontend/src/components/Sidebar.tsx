import type { Category } from '../types'

interface SidebarProps {
    categories: Category[]
    onToggleCategory: (category: Category) => void
}

function Sidebar({
    categories,
    onToggleCategory
}: SidebarProps) {

    return (
        <aside className="sidebar">

            <h1>PA</h1>
            <p>Personal Assistant</p>

            <hr />

            <h3>Calendars</h3>

            <label className="filter-item">
                <input
                    type="checkbox"
                    checked={categories.includes('FOOTBALL')}
                    onChange={() => onToggleCategory('FOOTBALL')}
                />

                <span className="indicator football" />
                Football
            </label>

            <label className="filter-item">
                <input
                    type="checkbox"
                    checked={categories.includes('F1')}
                    onChange={() => onToggleCategory('F1')}
                />

                <span className="indicator f1" />
                Formula 1
            </label>

        </aside>
    )
}

export default Sidebar