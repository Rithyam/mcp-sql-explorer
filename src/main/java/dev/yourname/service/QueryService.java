package dev.yourname.service;

import dev.yourname.dto.SqlResponse;
import dev.yourname.util.SqlValidator;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class QueryService {
    private final JdbcTemplate jdbc;

    public QueryService(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public SqlResponse runSql(String rawSql) {
        long start = System.currentTimeMillis();
        String safeSql = SqlValidator.sanitizeAndEnsureLimit(rawSql);
        List<Map<String, Object>> rows = jdbc.queryForList(safeSql);
        long elapsed = System.currentTimeMillis() - start;
        List<String> columns = rows.isEmpty() ? List.of() : rows.get(0).keySet().stream().toList();
        return new SqlResponse(columns, rows, elapsed, "OK");
    }
}
