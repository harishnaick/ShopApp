import { NavLink, useNavigate } from 'react-router-dom';
import api from '../services/api';
import { clearStoredUser } from '../services/authStorage';

export default function Navbar({ user, onLogout }) {
  const navigate = useNavigate();

  async function handleLogout() {
    try {
      await api.post('/logout');
    } catch (e) {
      // Even if it fails, we can still navigate away.
    } finally {
      clearStoredUser();
      if (onLogout) onLogout();
      navigate('/');
    }
  }

  const isLoggedIn = !!user;

  return (
    <header className="navbar">
      <div className="navbarInner">
        <div className="brand" onClick={() => navigate('/')}>
          ShopSphere
        </div>

        <nav className="navLinks">
          <NavLink to="/" className={({ isActive }) => (isActive ? 'active' : '')}>
            Home
          </NavLink>
          {!isLoggedIn ? (
            <>
              <NavLink to="/login" className={({ isActive }) => (isActive ? 'active' : '')}>
                Login
              </NavLink>
              <NavLink to="/register" className={({ isActive }) => (isActive ? 'active' : '')}>
                Register
              </NavLink>
            </>
          ) : (
            <>
              <span className="welcomeText">Welcome, {user.name}</span>
              <NavLink to="/cart" className={({ isActive }) => (isActive ? 'active' : '')}>
                Cart
              </NavLink>
              <NavLink to="/orders" className={({ isActive }) => (isActive ? 'active' : '')}>
                Orders
              </NavLink>
            </>
          )}
        </nav>

        {isLoggedIn ? (
          <button className="btn btnSecondary" onClick={handleLogout} type="button">
            Logout
          </button>
        ) : null}
      </div>
    </header>
  );
}

