import { useEffect, useState } from "react";
import { api } from "../api";
import LinkForm from "../components/LinkForm";
import LinksTable from "../components/LinksTable";
import "./Dashboard.css";

export default function Dashboard() {
  const [links, setLinks] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  async function load() {
    try {
      setLinks(await api("/api/links"));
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
      await api("/api/links/" + code, { method: "DELETE" });
      load();
    } catch (err) {
      setError(err.message);
    }
  }

  return (
    <>
      <LinkForm onCreated={load} />
      <section className="panel">
        <h2>My links</h2>
        {error && <p className="error">{error}</p>}
        {loading ? <p className="muted">Loading...</p>
                 : <LinksTable links={links} onDelete={remove} />}
      </section>
    </>
  );
}
