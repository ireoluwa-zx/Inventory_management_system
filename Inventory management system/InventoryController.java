import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/inventory")
public class InventoryController {
    
    private final ProductRepository repository;

    public InventoryController(ProductRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<Product> getAllItems() {
        return repository.findAll();
    }

    @PostMapping("/add")
    public Product addItem(@RequestBody Product product) {
        return repository.save(product);
    }
}