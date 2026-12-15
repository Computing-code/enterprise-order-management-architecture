package com.portfolio.oms.order;
import jakarta.validation.Valid; import org.springframework.http.HttpStatus; import org.springframework.web.bind.annotation.*; import java.util.List; import java.util.Map;
@RestController @RequestMapping("/api/orders")
public class OrderController {
 private final OrderRepository repo;private final OrderService service;
 public OrderController(OrderRepository r,OrderService s){repo=r;service=s;}
 @GetMapping public List<CustomerOrder> all(){return repo.findAll();}
 @GetMapping("/{id}") public CustomerOrder one(@PathVariable Long id){return repo.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));}
 @PostMapping @ResponseStatus(HttpStatus.CREATED) public CustomerOrder create(@Valid @RequestBody CreateOrderRequest r){return service.create(r);}
 @PatchMapping("/{id}/status") public CustomerOrder status(@PathVariable Long id,@RequestBody Map<String,String> body){return service.updateStatus(id,body.get("status"));}
}