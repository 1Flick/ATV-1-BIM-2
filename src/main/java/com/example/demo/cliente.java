package com.example.demo;

import jakarta.persistence.*;
import jdk.jfr.Enabled;

import java.util.List;

@Entity
public class cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;


    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<products> productsList;


    public  cliente(){
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<products> getProductsList() {
        return productsList;
    }

    public void setProductsList(List<products> productsList) {
        this.productsList = productsList;
    }
}
