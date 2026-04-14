import { Link, Outlet, useNavigate } from 'react-router-dom';
import { useAuth } from './state/AuthContext.jsx';

export default function App() {
  const { token, user, logout } = useAuth();
  const navigate = useNavigate();

  function handleLogout() {
    logout();
    navigate('/login');
  }

  return (
    <div className="app-shell">
      <header className="topbar">
        <Link to="/dashboard" className="brand">LoanFlow</Link>
        <nav className="nav-links">
          {token && (
            <>
              <Link to="/dashboard">Dashboard</Link>
              <Link to="/apply">Apply</Link>
              <span>{user?.name}</span>
              <button type="button" onClick={handleLogout}>Logout</button>
            </>
          )}
        </nav>
      </header>
      <main>
        <Outlet />
      </main>
    </div>
  );
}
