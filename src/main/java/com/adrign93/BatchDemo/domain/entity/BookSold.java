package com.adrign93.BatchDemo.domain.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * The Book sold entity
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "booksSolds")
public class BookSold {
    /**
     * The Id.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;

    /**
     * The Name.
     */
    private String name;

    /**
     * The Category.
     */
    private String category;

    /**
     * The Price.
     */
    private Double price;

    /**
     * The Net price.
     */
    private Double netPrice;

    /**
     * The Date.
     */
    private LocalDate date;
}
