package com.portfolio.oms.product;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController @RequestMapping("/api/products")
public class ProductController {
 private final ProductRepository repo;
 public ProductController(ProductRepository repo){this.repo=repo;}
 @GetMapping public List<Product> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Product create(@Valid @RequestBody Product p){
  if(repo.findBySku(p.getSku()).isPresent()) throw new IllegalArgumentException("SKU already exists");
  return repo.save(p);
 }
 @PutMapping("/{id}") public Product update(@PathVariable Long id,@Valid @RequestBody Product input){
  Product p=repo.findById(id).orElseThrow(()->new IllegalArgumentException("Product not found"));
  p.setName(input.getName());p.setSku(input.getSku());p.setPrice(input.getPrice());p.setStock(input.getStock());return repo.save(p);
 }
 @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT) public void delete(@PathVariable Long id){repo.deleteById(id);}
}