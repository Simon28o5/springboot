package com.flightbooking.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.flightbooking.DTO.BookingStatus;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class Booking {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	@Enumerated(EnumType.STRING)
	private BookingStatus status;
	@CreationTimestamp
	private LocalDateTime bookingDate;
	
	@JoinColumn
	@ManyToOne
	private Flight flight;
	
	
	@OneToMany(mappedBy = "booking",cascade = CascadeType.ALL)
    private List<Passenger> passenger;
	
	@JoinColumn
	@OneToOne(cascade = CascadeType.ALL)
	private Payment payment;
}
