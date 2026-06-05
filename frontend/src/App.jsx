import { useState, useEffect } from 'react'
import axios from 'axios'
import TodoList from './components/TodoList'
import TodoForm from './components/TodoForm'
import './App.css'

const API_URL = 'http://localhost:8080/api/todo'

function App() {
  const [todos, setTodos] = useState([])

  useEffect(() => {
    fetchTodos()
  }, [])

  const fetchTodos = async () => {
    try {
      const response = await axios.get(`${API_URL}/list`)
      setTodos(response.data)
    } catch (error) {
      console.error('Error fetching todos:', error)
    }
  }

  const addTodo = async (todo) => {
    try {
      const response = await axios.post(`${API_URL}/save`, todo)
      setTodos([...todos, response.data])
    } catch (error) {
      console.error('Error adding todo:', error)
    }
  }

  const toggleTodo = async (id) => {
    try {
      // Optimistic update
      setTodos(todos.map(t => t.id === id ? { ...t, completed: !t.completed } : t))
      await axios.patch(`${API_URL}/toggle/${id}`)
    } catch (error) {
      console.error('Error toggling todo:', error)
      fetchTodos() // Revert on error
    }
  }

  const deleteTodo = async (id) => {
    try {
      // Optimistic update
      setTodos(todos.filter(t => t.id !== id))
      await axios.delete(`${API_URL}/delete/${id}`)
    } catch (error) {
      console.error('Error deleting todo:', error)
      fetchTodos() // Revert on error
    }
  }

  return (
    <>
      <h1>Todo List</h1>
      <TodoForm onAdd={addTodo} />
      <TodoList todos={todos} onToggle={toggleTodo} onDelete={deleteTodo} />
    </>
  )
}

export default App
