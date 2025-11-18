package dev.yourname.dto;

import java.util.List;
import java.util.Map;

public class SqlResponse {
    private List<String> columns;
    private List<Map<String, Object>> rows;
    private long executionMs;
    private String message;

    public SqlResponse() {}

    public SqlResponse(List<String> columns, List<Map<String, Object>> rows, long executionMs, String message) {
        this.columns = columns;
        this.rows = rows;
        this.executionMs = executionMs;
        this.message = message;
    }

    public List<String> getColumns() { return columns; }
    public void setColumns(List<String> columns) { this.columns = columns; }

    public List<Map<String, Object>> getRows() { return rows; }
    public void setRows(List<Map<String, Object>> rows) { this.rows = rows; }

    public long getExecutionMs() { return executionMs; }
    public void setExecutionMs(long executionMs) { this.executionMs = executionMs; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
