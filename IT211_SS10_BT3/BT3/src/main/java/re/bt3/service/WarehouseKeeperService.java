package re.bt3.service;

import re.bt3.dto.KeeperRequest;
import re.bt3.entity.WarehouseKeeper;
import re.bt3.repository.WarehouseKeeperRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class WarehouseKeeperService {

    private final WarehouseKeeperRepository repository;

    public WarehouseKeeper create(KeeperRequest request) {

        WarehouseKeeper keeper = new WarehouseKeeper(
                null,
                request.getFullName(),
                request.getStaffCode()
        );

        repository.save(keeper);

        log.info(
                "Tạo nhân viên kho thành công: {}",
                keeper.getFullName()
        );

        return keeper;
    }
}