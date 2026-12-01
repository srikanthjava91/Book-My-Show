package com.vcube.moviebookingapp01.service;

import com.vcube.moviebookingapp01.entity.Booking;

public interface BookingService {

	public abstract Booking bookTicket(Booking booking, Long movieId);

	public abstract void cancelBooking(Long bookingId);

}
