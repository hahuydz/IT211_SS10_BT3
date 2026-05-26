package re.bt3.service;

import re.bt3.dto.ProductRequest;
import re.bt3.entity.Product;
import re.bt3.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    public Product create(ProductRequest request) {

        Product product = new Product(
                null,
                request.getName(),
                request.getQuantity(),
                request.getSku()
        );

        productRepository.save(product);

        log.info(
                "Tạo sản phẩm thành công: sku={}, quantity={}",
                product.getSku(),
                product.getQuantity()
        );

        return product;
    }
}