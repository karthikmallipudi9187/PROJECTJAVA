
package com.cinebook.model;

public record Movie(
    String id,
    String title,
    String language,
    String genre,
    String duration,
    String rating,
    String description,
    String posterUrl
) {}
