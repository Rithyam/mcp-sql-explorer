const express = require("express");
const axios = require("axios");
const cors = require("cors");
const app = express();
app.use(cors());
app.use(express.json());

const PORT = process.env.PORT || 4000;
// The Spring Boot backend base URL (adjust if you run backend elsewhere)
const BACKEND = process.env.BACKEND_URL || "http://localhost:8080";

// Simple manifest describing resources/tools (informational)
const manifest = {
  name: "mcp-sql-explorer-wrapper",
  description: "Wrapper exposing metadata and run_sql tools for LLMs",
  resources: [
    {
      name: "db_metadata",
      type: "http",
      description: "List database tables and basic schema",
      url: `${BACKEND}/metadata/tables`
    }
  ],
  tools: [
    {
      name: "get_table_info",
      description: "Get columns and sample rows for a table",
      method: "GET",
      urlTemplate: `${BACKEND}/metadata/tables/{table}`
    },
    {
      name: "run_sql",
      description: "Run a read-only SQL query (SELECT only). Returns rows.",
      method: "POST",
      url: `${BACKEND}/query/run`,
      inputSchema: { type: "object", properties: { sql: { type: "string" } }, required: ["sql"] }
    },
    {
      name: "nl_helper",
      description: "Return system prompt + schema to let LLM produce SQL",
      method: "POST",
      url: `${BACKEND}/query/nl`,
      inputSchema: { type: "object", properties: { question: { type: "string" } }, required: ["question"] }
    }
  ]
};

// serve manifest
app.get("/manifest", (req, res) => {
  res.json(manifest);
});

// proxy for metadata list
app.get("/metadata/tables", async (req, res) => {
  try {
    const r = await axios.get(`${BACKEND}/metadata/tables`);
    res.json(r.data);
  } catch (e) {
    res.status(e.response?.status || 500).json({ error: e.message });
  }
});

// proxy for table detail (path param)
app.get("/metadata/tables/:table", async (req, res) => {
  const table = req.params.table;
  try {
    const r = await axios.get(`${BACKEND}/metadata/tables/${encodeURIComponent(table)}`);
    res.json(r.data);
  } catch (e) {
    res.status(e.response?.status || 500).json({ error: e.message });
  }
});

// proxy for run_sql
app.post("/query/run", async (req, res) => {
  try {
    const r = await axios.post(`${BACKEND}/query/run`, req.body, { timeout: 20000 });
    res.json(r.data);
  } catch (e) {
    res.status(e.response?.status || 500).json({ error: e.response?.data || e.message });
  }
});

// proxy for nl helper
app.post("/query/nl", async (req, res) => {
  try {
    const r = await axios.post(`${BACKEND}/query/nl`, req.body, { timeout: 10000 });
    res.json(r.data);
  } catch (e) {
    res.status(e.response?.status || 500).json({ error: e.response?.data || e.message });
  }
});

app.listen(PORT, () => {
  console.log(`MCP wrapper running on http://localhost:${PORT}`);
  console.log(`Manifest available at: http://localhost:${PORT}/manifest`);
});
