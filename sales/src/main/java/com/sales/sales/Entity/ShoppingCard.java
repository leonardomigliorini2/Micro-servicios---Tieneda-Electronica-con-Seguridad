package com.sales.sales.Entity;

import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ShoppingCard {

   @Id
   @GeneratedValue(strategy = GenerationType.IDENTITY)
   private Long id;
   @ManyToMany
   @JoinTable(
           name = "shopping_card_list_product",
           joinColumns = @JoinColumn(name = "shopping_card_id"),
           inverseJoinColumns = @JoinColumn(name = "list_product_id")
   )
   @JsonDeserialize(as = ArrayList.class)
   private List<Product> listProduct;

   private Double totalShoppingCard;
   @Version
   private Integer version;

}
