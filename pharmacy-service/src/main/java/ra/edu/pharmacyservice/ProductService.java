package ra.edu.pharmacyservice;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class ProductService {
    private final ProductRepository productRepository;

    @Cacheable(value = "medicines", key = "#id")
    public Product getProductById(Long id) {
        log.info("Fetching product with ID: {}", id);
        return productRepository.findById(id).orElse(null);
    }

    public Product saveProduct(Product product) {
        log.info("Saving product with name: {}", product.getName());
        return productRepository.save(product);
    }

    @CacheEvict(value = "medicines", key = "#id")
    public Product updateProduct(Long id, Product productDetails) {
        Product product = getProductById(id);
        if (product != null) {
            product.setName(productDetails.getName());
            product.setSku(productDetails.getSku());
            product.setImportPrice(productDetails.getImportPrice());
            product.setStockQuantity(productDetails.getStockQuantity());
            product.setSellPrice(productDetails.getSellPrice());
            log.info("Updating product with ID: {}", id);
            return saveProduct(product);
        }
        return null;
    }
}
