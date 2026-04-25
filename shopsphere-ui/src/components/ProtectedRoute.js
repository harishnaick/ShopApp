import { Navigate, useLocation } from 'react-router-dom';

/**
 * Very small "route guard" for beginners.
 * If not logged in, redirect to /login.
 */
export default function ProtectedRoute({ isAuthed, children }) {
  const location = useLocation();

  if (!isAuthed) {
    return <Navigate to="/login" replace state={{ from: location.pathname }} />;
  }

  return children;
}

