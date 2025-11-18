package dev.yourname.controller;

import dev.yourname.dto.TableDetail;
import dev.yourname.dto.TableInfo;
import dev.yourname.service.MetadataService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/metadata")
public class MetadataController {
    private final MetadataService svc;

    public MetadataController(MetadataService svc) {
        this.svc = svc;
    }

    @GetMapping("/tables")
    public List<TableInfo> listTables() {
        return svc.listTables();
    }

    @GetMapping("/tables/{name}")
    public TableDetail getTable(@PathVariable("name") String name) {
        return svc.getTableDetail(name);
    }
}
