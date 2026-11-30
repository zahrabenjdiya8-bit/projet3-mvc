package ma.mundiapolis.projet3mvc.repository;

import ma.mundiapolis.projet3mvc.entities.Product;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class ProductRepositoryTest {
    @Autowired
    private ProductRepository productRepository;

    @Test
    void savesAndFindsProduct() {
        Product saved = productRepository.save(Product.builder()
                .name("Clavier")
                .price(250.0)
                .quantity(5)
                .build());

        assertThat(saved.getId()).isNotNull();
        assertThat(productRepository.findById(saved.getId()))
                .isPresent()
                .get()
                .extracting(Product::getName)
                .isEqualTo("Clavier");
    }

    @Test
    void searchesProductNamesIgnoringCase() {
        productRepository.save(Product.builder().name("Dao Search Marker").price(4000).quantity(3).build());
        productRepository.save(Product.builder().name("Printer").price(1200).quantity(2).build());

        List<Product> results = productRepository.findByNameContainingIgnoreCase("dao search marker");

        assertThat(results).extracting(Product::getName).containsExactly("Dao Search Marker");
    }
}

