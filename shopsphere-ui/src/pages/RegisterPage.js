import { useState } from 'react';
import { useNavigate } from 'react-router-dom';
import api from '../services/api';

export default function RegisterPage() {
  const navigate = useNavigate();
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');
  const [password, setPassword] = useState('');
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  async function handleSubmit(e) {
    e.preventDefault();
    setLoading(true);
    setMessage('');
    try {
      await api.post('/register', { name, email, password });
      setMessage('Registered successfully. Redirecting to login...');
      setTimeout(() => navigate('/login'), 800);
    } catch (err) {
      setMessage('Registration failed. Email might already be registered.');
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="authCard">
      <h2>Register</h2>
      {message ? <div className="alert">{message}</div> : null}

      <form onSubmit={handleSubmit} className="form">
        <label className="label">
          Name
          <input className="input" value={name} onChange={(e) => setName(e.target.value)} type="text" required />
        </label>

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
            minLength={6}
            required
          />
        </label>

        <button className="btn" type="submit" disabled={loading}>
          {loading ? 'Creating account...' : 'Register'}
        </button>
      </form>
    </div>
  );
}

