import { useState } from "react";
import { Link, Navigate, useNavigate } from "react-router-dom";
import { api } from "../api";
import { saveAuth, getToken } from "../auth";
import "./Auth.css";

// One page used for both /login and /register.
export default function Auth({ mode }) {
  const isLogin = mode === "login";
  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);
  const navigate = useNavigate();

  if (getToken()) return <Navigate to="/" />;

  async function submit(e) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      const data = await api(isLogin ? "/api/auth/login" : "/api/auth/register", {
        method: "POST",
        body: { username, password },
      });
      saveAuth(data);
      navigate("/");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <form className="panel auth" onSubmit={submit}>
      <h1>{isLogin ? "Sign in" : "Create account"}</h1>
      <div className="field">
        <label htmlFor="username">Username</label>
        <input id="username" value={username} autoComplete="username"
               onChange={(e) => setUsername(e.target.value)} />
      </div>
      <div className="field">
        <label htmlFor="password">Password</label>
        <input id="password" type="password" value={password}
               autoComplete={isLogin ? "current-password" : "new-password"}
               onChange={(e) => setPassword(e.target.value)} />
      </div>
      {error && <p className="error">{error}</p>}
      <button className="btn btn-primary" disabled={loading}>
        {loading ? "Please wait..." : isLogin ? "Sign in" : "Create account"}
      </button>
      <p className="muted">
        {isLogin ? <>No account? <Link to="/register">Create one</Link></>
                 : <>Already registered? <Link to="/login">Sign in</Link></>}
      </p>
    </form>
  );
}
