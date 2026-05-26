package re.bt3.repository;

import re.bt3.entity.WarehouseKeeper;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WarehouseKeeperRepository
        extends JpaRepository<WarehouseKeeper, Long> {
}