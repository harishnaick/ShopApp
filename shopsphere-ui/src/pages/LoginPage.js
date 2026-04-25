import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';
import { setStoredUser } from '../services/authStorage';

export default function LoginPage({ onLogin }) {
  const navigate = useNavigate();
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setLoading(true);
    setMessage('');
    try {
      const res = await api.post('/login', { email, password });
      const stored = setStoredUser(res.data);
      if (onLogin) onLogin(stored);
      navigate('/');
    } catch (err) {
      setMessage('Login failed. Check email/password.');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="authCard">
      <h2>Login</h2>
      <p className="muted">Login creates a session (cookie). Keep cookies enabled.</p>

      {message ? <div className="alert">{message}</div> : null}

      <form onSubmit={handleSubmit} className="form">
        <label className="label">
          Email
          <input className="input" value={email} onChange={(e) => setEmail(e.target.value)} type="email" required />
        </label>

        <label className="label">
          Password
          <input
            className="input"
            value={password}
            onChange={(e) => setPassword(e.target.value)}
            type="password"
            required
          />
        </label>

        <button className="btn" type="submit" disabled={loading}>
          {loading ? 'Logging in...' : 'Login'}
        </button>
      </form>
    </div>
  );
}

