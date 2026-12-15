package com.portfolio.oms.customer;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List;
@RestController @RequestMapping("/api/customers")
public class CustomerController {
 private final CustomerRepository repo; public CustomerController(CustomerRepository r){repo=r;}
 @GetMapping public List<Customer> all(){return repo.findAll();}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public Customer create(@Valid @RequestBody Customer c){return repo.save(c);}
}