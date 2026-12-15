package com.portfolio.oms.order;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*; import java.math.BigDecimal;
@Entity @Table(name="order_lines")
public class OrderLine {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 private Long productId; private String sku; private int quantity; private BigDecimal unitPrice;
 @JsonIgnore @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="order_id") private CustomerOrder order;
 public Long getId(){return id;} public Long getProductId(){return productId;} public void setProductId(Long v){productId=v;}
 public String getSku(){return sku;} public void setSku(String v){sku=v;}
 public int getQuantity(){return quantity;} public void setQuantity(int v){quantity=v;}
 public BigDecimal getUnitPrice(){return unitPrice;} public void setUnitPrice(BigDecimal v){unitPrice=v;}
 public CustomerOrder getOrder(){return order;} public void setOrder(CustomerOrder v){order=v;}
}