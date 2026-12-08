import { useState } from "react";
import "./LinksTable.css";

function formatDate(value) {
  return value ? new Date(value).toLocaleString([], { dateStyle: "medium", timeStyle: "short" }) : "-";
}

export default function LinksTable({ links, showOwner = false, onDelete }) {
  const [copied, setCopied] = useState("");

  async function copy(link) {
    await navigator.clipboard.writeText(link.shortUrl);
    setCopied(link.code);
    setTimeout(() => setCopied(""), 1500);
  }

  if (links.length === 0) return <p className="muted">No links yet.</p>;

  return (
    <div className="table-wrap">
      <table>
        <thead>
          <tr>
            <th>Short link</th>
            <th>Destination</th>
            {showOwner && <th>Owner</th>}
            <th className="num">Clicks</th>
            <th>Created</th>
            <th>Expires</th>
            <th></th>
          </tr>
        </thead>
        <tbody>
          {links.map((l) => (
            <tr key={l.code}>
              <td>
                <a href={l.shortUrl} target="_blank" rel="noreferrer">{l.code}</a>{" "}
                <button className="btn btn-small" onClick={() => copy(l)}>
                  {copied === l.code ? "Copied" : "Copy"}
                </button>
              </td>
              <td className="dest" title={l.longUrl}>{l.longUrl}</td>
              {showOwner && <td>{l.owner}</td>}
              <td className="num">{l.clickCount}</td>
              <td>{formatDate(l.createdAt)}</td>
              <td>{l.expired ? <span className="expired">Expired</span> : l.expiresAt ? formatDate(l.expiresAt) : "Never"}</td>
              <td><button className="btn btn-small btn-danger" onClick={() => onDelete(l.code)}>Delete</button></td>
            </tr>
          ))}
        </tbody>
      </table>
    </div>
  );
}
