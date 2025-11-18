package dev.yourname.dto;

public class TableInfo {
    private String tableName;
    private long rowCount;

    public TableInfo() {}

    public TableInfo(String tableName, long rowCount) {
        this.tableName = tableName;
        this.rowCount = rowCount;
    }

    public String getTableName() { return tableName; }
    public void setTableName(String tableName) { this.tableName = tableName; }

    public long getRowCount() { return rowCount; }
    public void setRowCount(long rowCount) { this.rowCount = rowCount; }
}
