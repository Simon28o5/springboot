package com.flightbooking.controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.DTO.BookingStatus;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Service.BookingService;
import com.flightbooking.entity.Booking;

@RestController
@RequestMapping("/booking")
public class BookingController {
	@Autowired
	private BookingService bookingservice;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking){
		return bookingservice.createBooking(booking);
	}
	
	@GetMapping("/all")
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		return bookingservice.getAll();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id){
		return bookingservice.getById(id);
	}
	
	@PutMapping("/update")
	public ResponseEntity<ResponseStructure<Booking>> updateBooking(@RequestBody Booking booking){
		return bookingservice.createBooking(booking);
	}
	
	@GetMapping("/flight/{id}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Integer id){
		return bookingservice.getBookingByFlightId(id);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBooking(@PathVariable Integer id){
		return bookingservice.deleteBoooking(id);
	}
	
	@GetMapping("/date/{bookingDate}")
	public ResponseEntity<ResponseStructure<List<Booking>>> findbookingByBookingDate(@PathVariable LocalDateTime bookingDate){
		return bookingservice.getBookingByDate(bookingDate);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> findbookingByStatus(@PathVariable BookingStatus status){
		return bookingservice.getBookingByStatus(status);
	}
	
}
