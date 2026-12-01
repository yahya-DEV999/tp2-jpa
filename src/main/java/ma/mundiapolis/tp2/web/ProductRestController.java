package ma.mundiapolis.tp2.web;

import java.util.List;

import ma.mundiapolis.tp2.entities.Product;
import ma.mundiapolis.tp2.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class ProductRestController {

    private final ProductRepository productRepository;

    public ProductRestController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/products")
    public List<Product> products() {
        return productRepository.findAll();
    }

    @GetMapping("/products/{id}")
    public Product findById(@PathVariable Long id) {
        return productRepository.findById(id).orElseThrow();
    }

    @GetMapping("/find/products")
    public List<Product> findProducts(@RequestParam(name = "kw",defaultValue = "") String kw) {
        return productRepository.findByNameContains(kw);
    }

    @PostMapping("/products")
    public Product save(@RequestBody Product product) {
        return productRepository.save(product);
    }

    @DeleteMapping("/product/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}
