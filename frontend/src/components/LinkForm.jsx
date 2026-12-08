import { useState } from "react";
import { api } from "../api";
import "./LinkForm.css";

export default function LinkForm({ onCreated }) {
  const [longUrl, setLongUrl] = useState("");
  const [expiresAt, setExpiresAt] = useState("");
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(false);

  async function submit(e) {
    e.preventDefault();
    setError("");
    setLoading(true);
    try {
      await api("/api/links", {
        method: "POST",
        body: { longUrl, expiresAt: expiresAt || null },
      });
      setLongUrl("");
      setExpiresAt("");
      onCreated();
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <form className="panel" onSubmit={submit}>
      <h2>New link</h2>
      <div className="form-row">
        <div className="field grow">
          <label htmlFor="url">Destination URL</label>
          <input id="url" value={longUrl} placeholder="https://example.com/some/long/page"
                 onChange={(e) => setLongUrl(e.target.value)} />
        </div>
        <div className="field">
          <label htmlFor="exp">Expires (optional)</label>
          <input id="exp" type="datetime-local" value={expiresAt}
                 onChange={(e) => setExpiresAt(e.target.value)} />
        </div>
        <button className="btn btn-primary" disabled={loading}>
          {loading ? "Creating..." : "Create link"}
        </button>
      </div>
      {error && <p className="error">{error}</p>}
    </form>
  );
}
