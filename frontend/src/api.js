import { getToken, clearAuth } from "./auth";

const BASE = "http://localhost:8080";

// One place that talks to the backend: adds the JWT, parses JSON, and turns errors into exceptions.
export async function api(path, { method = "GET", body } = {}) {
  const headers = {};
  const token = getToken();
  if (token) headers.Authorization = "Bearer " + token;
  if (body) headers["Content-Type"] = "application/json";

  const res = await fetch(BASE + path, {
    method,
    headers,
    body: body ? JSON.stringify(body) : undefined,
  });

  if (res.status === 204) return null;
  const data = await res.json().catch(() => null);

  if (!res.ok) {
    // Token expired or invalid while logged in: go back to sign in.
    if (res.status === 401 && token) {
      clearAuth();
      window.location.href = "/login";
    }
    throw new Error(data?.message || "Something went wrong");
  }
  return data;
}
