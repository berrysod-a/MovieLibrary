package com.ty.MovieLibrary;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class MovieController {

    @Autowired
    private MovieRepository movieRepository;

    // Home page - display all movies
    @GetMapping("/")
    public String home(Model model) {
        List<Movie> movies = movieRepository.findAll();
        model.addAttribute("movies", movies);
        model.addAttribute("isAdmin", true); // show Add/Delete buttons
        return "home"; // matches home.html
    }

    // Movie details page
    @GetMapping("/movies/{id}")
    public String movieDetails(@PathVariable Long id, Model model) {
        Movie movie = movieRepository.findById(id).orElse(null);
        model.addAttribute("movie", movie);
        return "movie-details";
    }

    // Add movie form
    @GetMapping("/add-movie")
    public String addMovieForm(Model model) {
        model.addAttribute("movie", new Movie()); // fixes th:object error
        return "add-movie"; // matches add-movie.html
    }

    // Save new movie
    @PostMapping("/add-movie")
    public String saveMovie(@ModelAttribute("movie") Movie movie) {
        movieRepository.save(movie); // saves movie in DB
        return "redirect:/"; // redirect to homepage
    }

    // Delete movie
    @GetMapping("/delete-movie/{id}")
    public String deleteMovie(@PathVariable Long id) {
        movieRepository.deleteById(id);
        return "redirect:/"; // redirect to homepage
    }
}