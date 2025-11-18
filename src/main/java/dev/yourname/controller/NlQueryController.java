package dev.yourname.controller;

import dev.yourname.dto.NlQueryRequest;
import dev.yourname.dto.NlQueryResponse;
import dev.yourname.service.MetadataService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/query")
public class NlQueryController {

    private final MetadataService metadataService;

    public NlQueryController(MetadataService metadataService) {
        this.metadataService = metadataService;
    }

    @PostMapping("/nl")
    public NlQueryResponse generateNlPrompt(@RequestBody NlQueryRequest request) {

        // Build schema: table -> columns
        var tables = metadataService.listTables();
        List<Map<String, Object>> schema = new ArrayList<>();

        for (var t : tables) {
            var detail = metadataService.getTableDetail(t.getTableName());
            Map<String, Object> entry = new HashMap<>();
            entry.put("table", t.getTableName());
            entry.put("columns", detail.getColumns().stream().map(c -> c.getName()).toList());
            schema.add(entry);
        }

        // System prompt for LLM
        String systemPrompt = """
You are an SQL assistant for a Postgres database.
Rules:
1. ALWAYS return a syntactically correct SQL SELECT query.
2. NEVER use INSERT, UPDATE, DELETE, DROP, ALTER, CREATE, GRANT, REVOKE, TRUNCATE.
3. The SQL must be read-only and safe.
4. When unsure, choose the simplest valid SQL.
5. Use only tables and columns listed in the schema.
6. Do NOT hallucinate tables or fields.
7. Include ORDER BY or LIMIT only if the user clearly asks.
""";

        return new NlQueryResponse(
                systemPrompt,
                request.getQuestion(),
                schema
        );
    }
}
