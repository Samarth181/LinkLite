import { useEffect, useState } from "react";
import { api } from "../api";
import LinksTable from "../components/LinksTable";
import "./Admin.css";

export default function Admin() {
  const [users, setUsers] = useState([]);
  const [links, setLinks] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  async function load() {
    try {
      setUsers(await api("/api/admin/users"));
      setLinks(await api("/api/admin/links"));
      setError("");
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => { load(); }, []);

  async function remove(code) {
    if (!window.confirm("Delete this link?")) return;
    try {
      await api("/api/admin/links/" + code, { method: "DELETE" });
      load();
    } catch (err) {
      setError(err.message);
    }
  }

  if (loading) return <p className="muted">Loading...</p>;

  return (
    <>
      {error && <p className="error">{error}</p>}

      <section className="panel">
        <h2>Users ({users.length})</h2>
        <div className="table-wrap">
          <table>
            <thead>
              <tr><th>ID</th><th>Username</th><th>Role</th><th>Joined</th></tr>
            </thead>
            <tbody>
              {users.map((u) => (
                <tr key={u.id}>
                  <td>{u.id}</td>
                  <td>{u.username}</td>
                  <td>{u.role}</td>
                  <td>{new Date(u.createdAt).toLocaleDateString()}</td>
                </tr>
              ))}
            </tbody>
          </table>
        </div>
      </section>

      <section className="panel">
        <h2>All links ({links.length})</h2>
        <LinksTable links={links} showOwner onDelete={remove} />
      </section>
    </>
  );
}
