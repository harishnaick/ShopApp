import './App.css';
import { Navigate, Route, Routes } from 'react-router-dom';
import { useEffect, useState } from 'react';
import Navbar from './components/Navbar';
import ProtectedRoute from './components/ProtectedRoute';
import HomePage from './pages/HomePage';
import LoginPage from './pages/LoginPage';
import RegisterPage from './pages/RegisterPage';
import CartPage from './pages/CartPage';
import OrdersPage from './pages/OrdersPage';
import api from './services/api';
import { clearStoredUser, setStoredUser } from './services/authStorage';

export default function App() {
  const [user, setUser] = useState(null);

  // On app load, trust the backend session cookie (not localStorage).
  // If session is valid => /me returns user => show welcome.
  // If session is invalid => clear localStorage => show logged-out navbar.
  useEffect(() => {
    async function init() {
      try {
        const res = await api.get('/me');
        const stored = setStoredUser(res.data);
        setUser(stored);
      } catch (e) {
        clearStoredUser();
        setUser(null);
      }
    }
    init();
  }, []);

  return (
    <div className="appShell">
      <Navbar user={user} onLogout={() => setUser(null)} />
      <main className="container">
        <Routes>
          <Route path="/" element={<HomePage />} />
          <Route path="/login" element={<LoginPage onLogin={(u) => setUser(u)} />} />
          <Route path="/register" element={<RegisterPage />} />
          <Route
            path="/cart"
            element={
              <ProtectedRoute isAuthed={!!user}>
                <CartPage />
              </ProtectedRoute>
            }
          />
          <Route
            path="/orders"
            element={
              <ProtectedRoute isAuthed={!!user}>
                <OrdersPage />
              </ProtectedRoute>
            }
          />
          <Route path="*" element={<Navigate to="/" replace />} />
        </Routes>
      </main>
    </div>
  );
}
