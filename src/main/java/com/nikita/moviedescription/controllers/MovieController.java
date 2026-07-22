package com.nikita.moviedescription.controllers;
import org.springframework.web.bind.annotation.ModelAttribute;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import com.nikita.moviedescription.models.Movie;
import org.apache.http.HttpException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Controller
public class MovieController {
    private List<Movie> movies = new ArrayList<>();
    private Client client = new Client();

    @GetMapping("/")
    public String index(Model model) {

        model.addAttribute("movie", new Movie());
        model.addAttribute("movies", movies);

        return "index";
    }

    @PostMapping("/add")
    public String addMovie(@ModelAttribute Movie movie)
            throws IOException, HttpException {

        GenerateContentResponse response =
                client.models.generateContent(
                        "gemini-3.5-flash",
                        "Write a short movie description for the movie " + movie.getTitle(),
                        null);

        movie.setDescription(response.text());

        movies.add(movie);

        return "redirect:/";
    }
}