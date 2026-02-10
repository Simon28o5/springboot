package com.flightbooking.Repository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.flightbooking.DTO.BookingStatus;
import com.flightbooking.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Integer> {
	public List<Booking> findByFlightId(Integer id);
	public List<Booking> findByBookingDate(LocalDateTime bookingDate);
	public List<Booking> findByStatus(BookingStatus status);
}
