package re.bt3.controller;

import re.bt3.dto.KeeperRequest;
import re.bt3.entity.WarehouseKeeper;
import re.bt3.service.WarehouseKeeperService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/keepers")
@RequiredArgsConstructor
public class WarehouseKeeperController {

    private final WarehouseKeeperService service;

    @PostMapping
    public WarehouseKeeper create(
            @RequestBody KeeperRequest request
    ) {

        return service.create(request);
    }
}
