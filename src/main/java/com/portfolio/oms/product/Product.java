package com.portfolio.oms.product;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
@Entity @Table(name="products")
public class Product {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @NotBlank private String sku;
 @NotBlank private String name;
 @NotNull @DecimalMin("0.0") private BigDecimal price;
 @Min(0) private int stock;
 public Long getId(){return id;} public String getSku(){return sku;} public void setSku(String v){sku=v;}
 public String getName(){return name;} public void setName(String v){name=v;}
 public BigDecimal getPrice(){return price;} public void setPrice(BigDecimal v){price=v;}
 public int getStock(){return stock;} public void setStock(int v){stock=v;}
}