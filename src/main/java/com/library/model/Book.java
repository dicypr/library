package com.library.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Book {
    private String id;
    private String title;
    private String author;
    private String genre;
    private int year;
    private boolean available;  // true = on shelf, false = borrowed
    private String borrowedBy;  // member name who borrowed it
}
