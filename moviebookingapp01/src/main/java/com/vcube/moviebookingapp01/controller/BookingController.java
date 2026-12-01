package com.vcube.moviebookingapp01.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.vcube.moviebookingapp01.entity.Booking;
import com.vcube.moviebookingapp01.repo.BookingRepository;
import com.vcube.moviebookingapp01.repo.MovieRepository;
import com.vcube.moviebookingapp01.service.BookingService;
@Controller
public class BookingController {

	private final BookingRepository bookingRepository;
	private final MovieRepository movieRepository;
	private final BookingService bookingService;

	public BookingController(BookingRepository bookingRepository, MovieRepository movieRepository,
			BookingService bookingService) {
		super();
		this.bookingRepository = bookingRepository;
		this.movieRepository = movieRepository;
		this.bookingService = bookingService;
	}

	@GetMapping("/bookings")
	public String viewBookings(Model model) {
		model.addAttribute("bookings", bookingRepository.findAll());
		return "bookings";
	}

	@GetMapping("/bookings/add")
	public String showBookingForm(@RequestParam(required = false) Long id, Model model) {

		model.addAttribute("booking", new Booking());
		model.addAttribute("movies", movieRepository.findAll());
		model.addAttribute("selectedMovieId", id);
		return "booking-form";
	}

	@PostMapping("/bookings/save")
	public String saveBooking(@ModelAttribute Booking booking, @RequestParam Long movieId, Model model) {

		try {

			bookingService.bookTicket(booking, movieId);
			return "redirect:/bookings";

		} catch (IllegalArgumentException e) {

			model.addAttribute("error", e.getMessage());
			model.addAttribute("booking", booking);
			model.addAttribute("movies", movieRepository.findAll());
			model.addAttribute("selectedMovieId", movieId);
			return "booking-form";
		}
	}

	@PostMapping("/bookings/cancel/{id}")
	public String cancelBooking(@PathVariable Long id) {
		bookingService.cancelBooking(id);
		return "redirect:/bookings";
	}
}
