package com.example.demo.customer;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, comment = "Nome do candango")
    private String name;

    @Column(nullable = false, comment = "Email do candango")
    private String email;

    @Column(comment = "Cpf do cliente")
    private String documentNumber;
}
