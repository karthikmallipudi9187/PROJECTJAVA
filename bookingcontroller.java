
package com.cinebook.controller;

import com.cinebook.model.Booking;
import com.cinebook.model.Movie;
import com.cinebook.service.MovieService;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@Controller
public class BookingController {

    private final MovieService movieService;

    public BookingController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("movies", movieService.getAllMovies());
        return "index";
    }

    @GetMapping("/movie/{id}")
    public String movieDetails(@PathVariable String id, Model model) {
        Movie movie = movieService.getMovieById(id);

        if (movie == null) {
            return "redirect:/";
        }

        model.addAttribute("movie", movie);
        return "movie";
    }

    @PostMapping("/book")
    public String bookTicket(
            @RequestParam String customerName,
            @RequestParam String email,
            @RequestParam String movieId,
            @RequestParam String theatre,
            @RequestParam String showTime,
            @RequestParam List<String> seats,
            HttpSession session,
            Model model) {

        Movie movie = movieService.getMovieById(movieId);

        if (movie == null || seats == null || seats.isEmpty()
                || seats.size() > 10
                || customerName.isBlank()
                || email.isBlank()) {
            return "redirect:/";
        }

        double totalAmount = seats.size() * 220.0;

        Booking booking = new Booking(
            UUID.randomUUID().toString().substring(0, 8).toUpperCase(),
            customerName,
            email,
            movie.title(),
            theatre,
            showTime,
            seats,
            totalAmount
        );

        session.setAttribute("booking", booking);
        model.addAttribute("booking", booking);

        return "confirmation";
    }
}
