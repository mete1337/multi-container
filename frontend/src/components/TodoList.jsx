import { FaTrash, FaCheck, FaUndo } from 'react-icons/fa'

function TodoList({ todos, onToggle, onDelete }) {
    if (todos.length === 0) {
        return <div className="card">No tasks yet! Add one above.</div>
    }

    return (
        <div className="card">
            {todos.map((todo) => (
                <div key={todo.id} className={`todo-item ${todo.completed ? 'completed' : ''}`}>
                    <div style={{ textAlign: 'left' }}>
                        <span style={{ display: 'block', fontWeight: 'bold' }}>{todo.title}</span>
                        {todo.description && <span style={{ fontSize: '0.9em', color: '#aaa' }}>{todo.description}</span>}
                    </div>
                    <div className="actions">
                        <button className="icon-btn check" onClick={() => onToggle(todo.id)}>
                            {todo.completed ? <FaUndo /> : <FaCheck />}
                        </button>
                        <button className="icon-btn delete" onClick={() => onDelete(todo.id)}>
                            <FaTrash />
                        </button>
                    </div>
                </div>
            ))}
        </div>
    )
}

export default TodoList
