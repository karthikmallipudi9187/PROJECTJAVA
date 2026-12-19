
package com.cinebook.model;

import java.util.List;

public record Booking(
    String bookingId,
    String customerName,
    String email,
    String movieTitle,
    String theatre,
    String showTime,
    List<String> seats,
    double totalAmount
) {}
