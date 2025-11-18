package dev.yourname.dto;

import java.util.List;
import java.util.Map;

public class TableDetail {
    private String tableName;
    private List<ColumnInfo> columns;
    // sample rows as list of column->value maps
    private List<Map<String, Object>> sampleRows;

    public TableDetail() {}

    public TableDetail(String tableName, List<ColumnInfo> columns, List<Map<String, Object>> sampleRows) {
        this.tableName = tableName;
        this.columns = columns;
        this.sampleRows = sampleRows;
    }

    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }

    public List<ColumnInfo> getColumns() { return columns; }
    public void setColumns(List<ColumnInfo> columns) { this.columns = columns; }

    public List<Map<String, Object>> getSampleRows() { return sampleRows; }
    public void setSampleRows(List<Map<String, Object>> sampleRows) { this.sampleRows = sampleRows; }
}
