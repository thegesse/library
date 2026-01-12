package com.geese.library.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "Loans")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Loans {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @ManyToOne
    @JoinColumn(name = "book_id") // Maps to your SQL book_id column
    private Book book;

    @ManyToOne
    @JoinColumn(name = "user_id") // Maps to your SQL user_id column
    private Users user;

    private String status;
}
