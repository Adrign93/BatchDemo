package com.adrign93.BatchDemo.domain.dto;

import com.adrign93.BatchDemo.enums.Category;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * The book sold dto
 */
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class BookSoldDTO {
    /** The name. */
    private String name;

    /** The category. */
    private Category category;

    /** The price. */
    private Double price;

    /** The date. */
    private String date;


}
