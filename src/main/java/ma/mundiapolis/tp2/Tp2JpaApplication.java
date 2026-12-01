package ma.mundiapolis.tp2;

import java.util.List;

import ma.mundiapolis.tp2.entities.Product;
import ma.mundiapolis.tp2.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Tp2JpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(Tp2JpaApplication.class, args);
    }

    @Bean
    CommandLineRunner start(ProductRepository productRepository) {
        return args -> {
            // 1. Ajouter des produits
            Product p1 = new Product(null,"Computer",3400,2);
            Product p2 = new Product();
            p2.setName("Printer");
            p2.setPrice(1200);
            p2.setQuantity(4);
            Product p3 = Product.builder().name("Smart Watch").price(900).quantity(7).build();
            productRepository.save(p1);
            productRepository.save(p2);
            productRepository.save(p3);

            List<Product> products = productRepository.findAll();
            products.forEach(p -> {
                System.out.println(p.toString());
            });
        };
    }
    }





