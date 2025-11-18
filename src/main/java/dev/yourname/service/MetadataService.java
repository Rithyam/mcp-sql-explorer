package dev.yourname.service;

import dev.yourname.dto.ColumnInfo;
import dev.yourname.dto.TableDetail;
import dev.yourname.dto.TableInfo;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MetadataService {
    private final JdbcTemplate jdbc;

    public MetadataService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<TableInfo> listTables() {
        // fetch table names in public schema
        List<Map<String, Object>> rows = jdbc.queryForList(
                "SELECT table_name FROM information_schema.tables WHERE table_schema = 'public' AND table_type='BASE TABLE' ORDER BY table_name");
        return rows.stream()
                .map(r -> (String) r.get("table_name"))
                .map(t -> {
                    Long count = 0L;
                    try {
                        count = jdbc.queryForObject("SELECT count(*) FROM " + t, Long.class);
                    } catch (Exception ex) {
                        // if count fails (e.g., permission), set -1 as unknown
                        count = -1L;
                    }
                    return new TableInfo(t, count);
                }).toList();
    }

    public TableDetail getTableDetail(String tableName) {
        List<Map<String, Object>> cols = jdbc.queryForList(
                "SELECT column_name, data_type FROM information_schema.columns WHERE table_schema = 'public' AND table_name = ? ORDER BY ordinal_position",
                tableName);

        List<ColumnInfo> columnInfos = cols.stream()
                .map(r -> new ColumnInfo((String) r.get("column_name"), (String) r.get("data_type")))
                .toList();

        List<Map<String, Object>> sampleRows;
        try {
            sampleRows = jdbc.queryForList("SELECT * FROM " + tableName + " LIMIT 5");
        } catch (Exception ex) {
            sampleRows = List.of();
        }

        return new TableDetail(tableName, columnInfos, sampleRows);
    }
}
