package com.example.demo.customer;


import jakarta.persistence.*;

@Entity
@Table(name = "customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.TABLE)
    private Long id;

    @Column(nullable = false, comment = "Nome do candango")
    private String name;

    @Column(nullable = false, comment = "Email do candango")
    private String email;

    @Column(nullable = true, comment = "Cpf do cliente")
    private String documentNumber;

    public Customer(String name, String email, String documentNumber) {
        this.name = name;
        this.email = email;
        this.documentNumber = documentNumber;
    }

    protected Customer() {
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }
}
