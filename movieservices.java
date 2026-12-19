
package com.cinebook.service;

import com.cinebook.model.Movie;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final List<Movie> movies = List.of(
        new Movie(
            "1", "Stellar Run", "English", "Sci-Fi / Adventure",
            "2h 18m", "8.9",
            "An astronaut discovers a mysterious signal that could change humanity's future.",
            "https://images.unsplash.com/photo-1446776811953-b23d57bd21aa?w=600"
        ),
        new Movie(
            "2", "The Last Signal", "Telugu", "Thriller / Mystery",
            "2h 06m", "8.4",
            "A detective investigates a strange signal connected to a missing person.",
            "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?w=600"
        ),
        new Movie(
            "3", "City of Dreams", "Hindi", "Drama / Romance",
            "2h 12m", "8.1",
            "Two strangers meet in a busy city and discover an unexpected connection.",
            "https://images.unsplash.com/photo-1519608487953-e999c86e7455?w=600"
        ),
        new Movie(
            "4", "Wild Horizon", "English", "Action / Adventure",
            "2h 24m", "8.7",
            "An adventure across unexplored landscapes becomes a fight for survival.",
            "https://images.unsplash.com/photo-1470770841072-f978cf4d019e?w=600"
        ),
        new Movie(
            "5", "Midnight Metro", "Tamil", "Crime / Thriller",
            "1h 58m", "7.9",
            "A late-night train journey turns into a suspenseful investigation.",
            "https://images.unsplash.com/photo-1519501025264-65ba15a82390?w=600"
        ),
        new Movie(
            "6", "Little Big World", "Telugu", "Family / Comedy",
            "2h 02m", "8.2",
            "A heartwarming family discovers happiness through a series of funny events.",
            "https://images.unsplash.com/photo-1478720568477-152d9b164e26?w=600"
        )
    );

    public List<Movie> getAllMovies() {
        return movies;
    }

    public Movie getMovieById(String id) {
        return movies.stream()
            .filter(movie -> movie.id().equals(id))
            .findFirst()
            .orElse(null);
    }
}
