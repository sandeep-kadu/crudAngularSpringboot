package com.crudAngularSpringboot.crudAngularSpringboot;

import jakarta.persistence.*;

@Entity
public class Tractor {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private String name;
  private String model;
  private Double price;

  public Tractor() { }

  public Tractor(String name, String model, Double price) {
    this.name = name;
    this.model = model;
    this.price = price;
  }

  public Long getId() { return id; }
  public void setId(Long id) { this.id = id; }

  public String getName() { return name; }
  public void setName(String name) { this.name = name; }

  public String getModel() { return model; }
  public void setModel(String model) { this.model = model; }

  public Double getPrice() { return price; }
  public void setPrice(Double price) { this.price = price; }
}
