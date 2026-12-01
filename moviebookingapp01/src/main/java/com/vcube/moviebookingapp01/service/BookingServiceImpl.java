package com.vcube.moviebookingapp01.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.vcube.moviebookingapp01.entity.Booking;
import com.vcube.moviebookingapp01.entity.Movie;
import com.vcube.moviebookingapp01.repo.BookingRepository;
import com.vcube.moviebookingapp01.repo.MovieRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingServiceImpl implements BookingService {

	private final BookingRepository bookingRepository;
	private final MovieRepository movieRepository;

	public BookingServiceImpl(BookingRepository bookingRepository, MovieRepository movieRepository) {
		super();
		this.bookingRepository = bookingRepository;
		this.movieRepository = movieRepository;
	}

	@Override
	@Transactional
	public Booking bookTicket(Booking booking, Long movieId) {

		///1) Retrieve the movie.
		Movie movie = movieRepository.findById(movieId)
				.orElseThrow(() -> new IllegalArgumentException("Movie not found"));

		///2) Check available seats.
		int requestedSeats = booking.getSeatsBooked();
		if (requestedSeats <= 0) {
			throw new IllegalArgumentException("Please enter a valid number of seats");
		}

		if (requestedSeats > movie.getAvailableSeats()) {
			throw new IllegalArgumentException("Only " + movie.getAvailableSeats() + " seats are available");
		}

		///3) Calculate the total amount.
		BigDecimal totalAmount = movie.getPrice().multiply(BigDecimal.valueOf(requestedSeats));

		///4) Reduce the available seats.
		movie.setAvailableSeats(movie.getAvailableSeats() - requestedSeats);

		////5) Save the booking.
		booking.setMovie(movie);
		booking.setTotalAmount(totalAmount);
		booking.setBookingDate(LocalDateTime.now());

		movieRepository.save(movie);
		return bookingRepository.save(booking);
	}

	///When a booking is cancelled, restore the seats.	
	@Override
	@Transactional
	public void cancelBooking(Long bookingId) {
		Booking booking = bookingRepository.findById(bookingId)
				.orElseThrow(() -> new IllegalArgumentException("Booking not found"));

		Movie movie = booking.getMovie();

		movie.setAvailableSeats(movie.getAvailableSeats() + booking.getSeatsBooked());
		movieRepository.save(movie);
		bookingRepository.delete(booking);

	}

}
