package com.polarbookshop.catalog_service.domain;

public record Book (
        String isbn,
        String author,
        String title,
        Double price
) {
}
