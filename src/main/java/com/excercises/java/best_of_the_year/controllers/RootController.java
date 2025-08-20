package com.excercises.java.best_of_the_year.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.*;

import com.excercises.java.best_of_the_year.models.Movie;
import com.excercises.java.best_of_the_year.models.Song;

@Controller
@RequestMapping("/")
public class RootController {

    @GetMapping("/")
    public String title(Model model) {
        model.addAttribute("name", "Brian");
        model.addAttribute("surname", "Tura");
        return "root";
    }

    private List<Movie> getBestMovies() {

        List<Movie> list = new ArrayList<Movie>();
        list.add(new Movie(1, "Inglorius Basterds"));
        list.add(new Movie(2, "The Big Short"));
        list.add(new Movie(3, "Transformers"));
        list.add(new Movie(4, "The Wolf Of WallStreet"));

        return list;
    }

    private List<Song> getBestSongs() {

        List<Song> list = new ArrayList<Song>();
        list.add(new Song(1, "Do I Wanna Know"));
        list.add(new Song(2, "R U Mine"));
        list.add(new Song(3, "Starboy"));
        list.add(new Song(4, "Coraline"));

        return list;
    }

    @GetMapping("/movies")
    public String movies(Model model) {
        model.addAttribute("title", "Movies");
        model.addAttribute("list", getBestMovies());

        return "list";
    }

    @GetMapping("/songs")
    public String songs(Model model) {
        model.addAttribute("title", "Songs");
        model.addAttribute("list", getBestSongs());

        return "list";
    }

    @GetMapping("/movies/{id}")
    public String movieDetails(Model model,
            @PathVariable("id") int id) {
        Movie movieFound = null;

        for (Movie movie : getBestMovies()) {
            if (movie.getId() == id) {
                movieFound = movie;
            }
        }

        model.addAttribute("id", id);
        model.addAttribute("item", movieFound);

        return "details";
    }

    @GetMapping("/songs/{id}")
    public String songDetails(Model model,
            @PathVariable("id") int id) {
        Song songFound = null;

        for (Song song : getBestSongs()) {
            if (song.getId() == id) {
                songFound = song;
            }
        }

        model.addAttribute("id", id);
        model.addAttribute("item", songFound);

        return "details";
    }

}
