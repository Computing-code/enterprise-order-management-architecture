package com.portfolio.oms.order;
import com.portfolio.oms.customer.CustomerRepository; import com.portfolio.oms.product.*;
import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
@Service
public class OrderService {
 private final OrderRepository orders; private final ProductRepository products; private final CustomerRepository customers;
 public OrderService(OrderRepository o,ProductRepository p,CustomerRepository c){orders=o;products=p;customers=c;}
 @Transactional public CustomerOrder create(CreateOrderRequest request){
  if(!customers.existsById(request.customerId())) throw new IllegalArgumentException("Customer not found");
  CustomerOrder order=new CustomerOrder();order.setCustomerId(request.customerId());order.setStatus("CONFIRMED");order.setPaymentStatus("PENDING");
  BigDecimal total=BigDecimal.ZERO;
  for(var item:request.items()){
   Product p=products.findById(item.productId()).orElseThrow(()->new IllegalArgumentException("Product not found: "+item.productId()));
   if(p.getStock()<item.quantity()) throw new IllegalArgumentException("Insufficient stock for "+p.getSku());
   p.setStock(p.getStock()-item.quantity());products.save(p);
   OrderLine line=new OrderLine();line.setProductId(p.getId());line.setSku(p.getSku());line.setQuantity(item.quantity());line.setUnitPrice(p.getPrice());
   order.addItem(line);total=total.add(p.getPrice().multiply(BigDecimal.valueOf(item.quantity())));
  }
  order.setTotal(total);return orders.save(order);
 }
 @Transactional public CustomerOrder updateStatus(Long id,String status){
  CustomerOrder o=orders.findById(id).orElseThrow(()->new IllegalArgumentException("Order not found"));
  if(!java.util.Set.of("PROCESSING","SHIPPED","DELIVERED","CANCELLED").contains(status)) throw new IllegalArgumentException("Unsupported status");
  if("CANCELLED".equals(status)&&!"CANCELLED".equals(o.getStatus())){
   for(OrderLine line:o.getItems()){Product p=products.findById(line.getProductId()).orElseThrow();p.setStock(p.getStock()+line.getQuantity());}
  }
  o.setStatus(status);return o;
 }
}