import { Link, useLocation, useNavigate } from "react-router-dom";
import { getUser, clearAuth } from "../auth";
import "./Navbar.css";

export default function Navbar() {
  useLocation(); // re-renders the bar on every page change, so it updates after sign in/out
  const navigate = useNavigate();
  const user = getUser();

  function signOut() {
    clearAuth();
    navigate("/login");
  }

  return (
    <header className="topbar">
      <div className="topbar-inner">
        <Link to="/" className="brand">LinkLite</Link>
        {user && (
          <nav>
            <Link to="/">My links</Link>
            {user.role === "ADMIN" && <Link to="/admin">Admin</Link>}
            <span className="who">{user.username} <small>{user.role}</small></span>
            <button className="btn" onClick={signOut}>Sign out</button>
          </nav>
        )}
      </div>
    </header>
  );
}
