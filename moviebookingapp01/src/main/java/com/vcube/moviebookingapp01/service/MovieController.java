package com.vcube.moviebookingapp01.service;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.vcube.moviebookingapp01.entity.Movie;
import com.vcube.moviebookingapp01.repo.BookingRepository;
import com.vcube.moviebookingapp01.repo.MovieRepository;

import jakarta.validation.Valid;


//CRUD
@Controller
public class MovieController {

	public MovieController(MovieRepository movieRepository, BookingRepository bookingRepository) {
		super();
		this.movieRepository = movieRepository;
		this.bookingRepository = bookingRepository;
	}

	public final MovieRepository movieRepository;
	public final BookingRepository bookingRepository;

	@GetMapping("/")
	public String home(Model model) {
		model.addAttribute("movies", movieRepository.findAll());
		return "index";
	}

	@GetMapping("/movies")
	public String viewMovies(Model model) {
		model.addAttribute("movies", movieRepository.findAll());
		return "movies";
	}

	@GetMapping("/movies/add")
	public String addMovie(Model model) {
		model.addAttribute("movie", new Movie());
		return "movie-form";
	}

	@PostMapping("/movies/save")
	public String saveMovie(@Valid @ModelAttribute("movie") Movie movie, BindingResult result, Model model) {
		if (result.hasErrors()) {
			return "movie-form";
		}

		if (movie.getId() == null) {
			movie.setAvailableSeats(movie.getTotalSeats());
		} else {
			Movie existingMovie = movieRepository.findById(movie.getId()).orElseThrow();
			int alreadyBooked = existingMovie.getTotalSeats() - existingMovie.getAvailableSeats();

			if (movie.getTotalSeats() < alreadyBooked) {
				result.rejectValue("totalSeats", "invalid", "Total seats cannot be less than already booked seats");
				return "movie-form";
			}

			movie.setAvailableSeats(movie.getTotalSeats() - alreadyBooked);// 20
		}

		movieRepository.save(movie);
		return "redirect:/movies";
	}

	@GetMapping("/movies/edit/{id}")
	public String editMovie(@PathVariable Long id, Model model) {
		Movie movie = movieRepository.findById(id).orElseThrow();
		model.addAttribute("movie", movie);
		return "movie-form";
	}

	@PostMapping("/movies/delete/{id}")
	public String deleteMovie(@PathVariable Long id) {

		// Do not delete a movie that has bookings.
		if (bookingRepository.existsByMovieId(id)) {
			return "redirect:/movies?error=bookings";
		}
		movieRepository.deleteById(id);
		return "redirect:/movies";
	}

}
