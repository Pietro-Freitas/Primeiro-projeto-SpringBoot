package com.example.productsapi.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//Pojo -> Plain Old Java Object

@Entity
@Table // Opcional caso o nome da tabela seja igual ao da classe
public class Product{

    @Id // Diz que é chave primária
    @Column(name = "id") // Opcional caso a coluna do sql seja  igual ao nome do atributo
    private String id;

    @Column
    private String name;

    @Column
    private String description;

    @Column
    private Double price;

    // Getters and Setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", price=" + price +
                '}';
    }
}
