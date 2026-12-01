package com.vcube.moviebookingapp01.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.vcube.moviebookingapp01.entity.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

	boolean existsByMovieId(Long movieId);

}
