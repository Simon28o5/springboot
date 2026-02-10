package com.flightbooking.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class Payment {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	private String paymentStatus;
	@CreationTimestamp
	private LocalDate paymentDate;
	private String paymentMode;
	private Double totalAmount;
	
	@JsonIgnore
	@OneToOne(mappedBy = "payment")
	private Booking booking;

	
	
}
