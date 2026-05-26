package re.bt3.controller;

import re.bt3.dto.ProductRequest;
import re.bt3.entity.Product;
import re.bt3.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping
    public Product create(
            @RequestBody ProductRequest request
    ) {

        return service.create(request);
    }
}
