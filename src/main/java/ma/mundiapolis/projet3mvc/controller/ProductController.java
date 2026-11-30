package ma.mundiapolis.projet3mvc.controller;

import jakarta.validation.Valid;
import ma.mundiapolis.projet3mvc.entities.Product;
import ma.mundiapolis.projet3mvc.repository.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/products";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/products")
    public String listProducts(@RequestParam(name = "q", required = false) String query, Model model) {
        var products = query == null || query.isBlank()
                ? productRepository.findAll(Sort.by(Sort.Direction.ASC, "name"))
                : productRepository.findByNameContainingIgnoreCase(query.trim());
        model.addAttribute("products", products);
        model.addAttribute("q", query == null ? "" : query);
        return "products/list";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        model.addAttribute("product", new Product());
        model.addAttribute("formTitle", "Ajouter un produit");
        return "products/form";
    }

    @PostMapping("/products")
    public String createProduct(@Valid Product product, BindingResult bindingResult,
                                Model model, RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("formTitle", "Ajouter un produit");
            return "products/form";
        }
        product.setId(null);
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Le produit a été ajouté.");
        return "redirect:/products";
    }

    @GetMapping("/products/{id}/edit")
    public String editProduct(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Produit introuvable : " + id));
        model.addAttribute("product", product);
        model.addAttribute("formTitle", "Modifier le produit");
        return "products/form";
    }

    @PostMapping("/products/{id}")
    public String updateProduct(@PathVariable Long id, @Valid Product product,
                                BindingResult bindingResult, Model model,
                                RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            product.setId(id);
            model.addAttribute("formTitle", "Modifier le produit");
            return "products/form";
        }
        if (!productRepository.existsById(id)) {
            throw new IllegalArgumentException("Produit introuvable : " + id);
        }
        product.setId(id);
        productRepository.save(product);
        redirectAttributes.addFlashAttribute("successMessage", "Le produit a été modifié.");
        return "redirect:/products";
    }

    @PostMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        if (productRepository.existsById(id)) {
            productRepository.deleteById(id);
            redirectAttributes.addFlashAttribute("successMessage", "Le produit a été supprimé.");
        }
        return "redirect:/products";
    }
}
