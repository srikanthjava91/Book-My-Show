package com.vcube.moviebookingapp01.entity;

import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;


import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "movie73")
@Setter
@Getter
public class Movie {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Movie name is required")
	@Column(name = "movie_name", nullable = false)
	private String movieName;

	@NotBlank(message = "Language is required")
	private String language;

	@NotBlank(message = "Genre is required")
	private String genre;

	@NotNull(message = "Ticket price is required")
	@DecimalMin(value = "0.01", message = "Price must be positive")
	private BigDecimal price;

	@NotNull
	@Min(value = 1, message = "Total seats must be at least 1")
	@Column(name = "total_seats")
	private Integer totalSeats;

	@Column(name = "available_seats")
	private Integer availableSeats;

}
