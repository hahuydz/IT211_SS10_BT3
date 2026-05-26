package re.bt3.controller;

import re.bt3.dto.ImportExportRequest;
import re.bt3.entity.Product;
import re.bt3.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/inventory")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService service;

    @PostMapping("/import")
    public String importProduct(
            @RequestBody ImportExportRequest request
    ) {

        return service.importProduct(request);
    }

    @PostMapping("/export")
    public String exportProduct(
            @RequestBody ImportExportRequest request
    ) {

        return service.exportProduct(request);
    }

    @GetMapping("/low-stock")
    public List<Product> lowStock() {

        return service.lowStock();
    }
}