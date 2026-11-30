package ma.mundiapolis.projet3mvc;

import ma.mundiapolis.projet3mvc.entities.Product;
import ma.mundiapolis.projet3mvc.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Projet3MvcApplication {

    public static void main(String[] args) {
        SpringApplication.run(Projet3MvcApplication.class, args);
    }

    @Bean
    CommandLineRunner seedProducts(ProductRepository productRepository) {
        return args -> {
            if (productRepository.count() == 0) {
                productRepository.save(Product.builder()
                        .name("computer")
                        .price(5400)
                        .quantity(12)
                        .build());
                productRepository.save(Product.builder()
                        .name("printer")
                        .price(5400)
                        .quantity(12)
                        .build());
                productRepository.save(Product.builder()
                        .name("Smart phone")
                        .price(5400)
                        .quantity(12)
                        .build());
            }
            productRepository.findAll().forEach(System.out::println);
        };
    }
}
