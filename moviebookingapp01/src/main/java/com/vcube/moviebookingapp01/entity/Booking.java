package com.vcube.moviebookingapp01.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "booking73")
@Setter
@Getter
public class Booking {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@NotBlank(message = "Customer name is required")
	@Column(name = "customer_name", nullable = false)
	private String customerName;

	@NotBlank(message = "Mobile number is required")
	@Column(nullable = false)
	private String mobile;

	@NotNull(message = "Number of seats is required")
	@Min(value = 1, message = "At least one ticket is required")
	@Column(name = "seats_booked")
	private Integer seatsBooked;

	@Column(name = "total_amount")
	private BigDecimal totalAmount;

	@Column(name = "booking_date")
	private LocalDateTime bookingDate;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "movie_id", nullable = false)
	private Movie movie;

}
