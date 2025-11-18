package dev.yourname.controller;

import dev.yourname.dto.SqlRequest;
import dev.yourname.dto.SqlResponse;
import dev.yourname.service.QueryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/query")
public class QueryController {
    private final QueryService svc;

    public QueryController(QueryService svc) {
        this.svc = svc;
    }

    @PostMapping("/run")
    public ResponseEntity<?> run(@RequestBody SqlRequest request) {
        try {
            SqlResponse response = svc.runSql(request.getSql());
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(Map.of("error", ex.getMessage()));
        } catch (Exception ex) {
            // don't leak raw DB exceptions; return generic message
            return ResponseEntity.status(500).body(Map.of("error", "Execution failed: " + ex.getMessage()));
        }
    }
}
