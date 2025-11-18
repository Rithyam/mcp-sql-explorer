# MCP SQL Explorer — README

A tiny MCP-ready project that exposes read-only SQL access to a PostgreSQL demo DB and helper endpoints to let LLMs query your data safely.

Repo contains:
- `spring/` — Spring Boot backend (Java) exposing `/metadata/*`, `/query/run`, `/query/nl`
- `db/init/*` — SQL schema + seed data used by Docker PostgreSQL
- `mcp-wrapper/` — small Node.js proxy that exposes a manifest and proxies calls to Spring (useful for LLM tool integration)

---

## Quick overview

- Backend (Spring Boot) provides:
    - `GET /metadata/tables` — list tables + row counts
    - `GET /metadata/tables/{name}` — columns + sample rows
    - `POST /query/run` — run read-only SQL (SELECT only; validator enforced)
    - `POST /query/nl` — returns system prompt + schema to help an LLM generate safe SQL

- Node wrapper (`mcp-wrapper`) serves:
    - `GET  /manifest` — informational manifest
    - `GET  /metadata/tables` (proxy)
    - `GET  /metadata/tables/{table}` (proxy)
    - `POST /query/run` (proxy)
    - `POST /query/nl` (proxy)

---

## Prerequisites

- Java 17+ or Java 22 (JDK installed)
- Maven (or use `./mvnw`)
- Docker & Docker Compose
- Node.js (v16+) + npm (or yarn)
- `curl` and optionally `jq` for pretty JSON

---
