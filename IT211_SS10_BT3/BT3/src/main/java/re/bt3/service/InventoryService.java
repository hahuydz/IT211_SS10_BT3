package re.bt3.service;

import re.bt3.dto.ImportExportRequest;
import re.bt3.entity.Product;
import re.bt3.repository.ProductRepository;
import re.bt3.repository.WarehouseKeeperRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryService {

    private final ProductRepository productRepository;

    private final WarehouseKeeperRepository keeperRepository;

    @Transactional
    public String importProduct(ImportExportRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho id={}",
                                request.getKeeperId()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(() -> {

                log.warn(
                        "Không tìm thấy SKU={}",
                        request.getSku()
                );

                return new IllegalArgumentException(
                        "Không tìm thấy SKU"
                );
            });

            product.setQuantity(
                    product.getQuantity() + request.getQuantity()
            );

            productRepository.save(product);

            log.info(
                    "Nhập kho thành công sku={}, quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

            return "Nhập kho thành công";

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi nhập kho sku={}",
                    request.getSku(),
                    e
            );

            throw e;
        }
    }

    @Transactional
    public String exportProduct(ImportExportRequest request) {

        try {

            keeperRepository.findById(request.getKeeperId())
                    .orElseThrow(() -> {

                        log.warn(
                                "Không tìm thấy nhân viên kho id={}",
                                request.getKeeperId()
                        );

                        return new IllegalArgumentException(
                                "Không tìm thấy nhân viên kho"
                        );
                    });

            Product product = productRepository.findBySku(
                    request.getSku()
            ).orElseThrow(() -> {

                log.warn(
                        "Không tìm thấy SKU={}",
                        request.getSku()
                );

                return new IllegalArgumentException(
                        "Không tìm thấy SKU"
                );
            });

            if (request.getQuantity() > product.getQuantity()) {

                log.warn(
                        "Xuất kho vượt tồn kho sku={}, tồn={}, yêu cầu={}",
                        request.getSku(),
                        product.getQuantity(),
                        request.getQuantity()
                );

                throw new IllegalArgumentException(
                        "Số lượng xuất hàng vượt quá tồn kho hiện tại!"
                );
            }

            productRepository.exportProduct(
                    request.getSku(),
                    request.getQuantity()
            );

            log.info(
                    "Xuất kho thành công sku={}, quantity={}",
                    request.getSku(),
                    request.getQuantity()
            );

            return "Xuất kho thành công";

        } catch (DataAccessException e) {

            log.error(
                    "Lỗi DB khi xuất kho sku={}",
                    request.getSku(),
                    e
            );

            throw e;
        }
    }

    public List<Product> lowStock() {

        return productRepository.findByQuantityLessThan(5L);
    }
}
