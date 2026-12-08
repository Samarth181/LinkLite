import { Navigate } from "react-router-dom";
import { getToken, getUser } from "../auth";
import "./ProtectedRoute.css";

// Only lets logged-in users in. The real security is on the server; this is just for good UX.
export default function ProtectedRoute({ children, adminOnly = false }) {
  if (!getToken()) return <Navigate to="/login" />;
  if (adminOnly && getUser()?.role !== "ADMIN") return <Navigate to="/" />;
  return children;
}
