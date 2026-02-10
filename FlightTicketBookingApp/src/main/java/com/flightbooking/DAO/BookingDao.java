package com.flightbooking.DAO;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.flightbooking.DTO.BookingStatus;
import com.flightbooking.Repository.BookingRepository;
import com.flightbooking.entity.Booking;

import jakarta.transaction.Transactional;

@Repository
public class BookingDao {
	@Autowired
	private BookingRepository bookingRepo;
	
	public Booking createBooking(Booking booking) {
		return bookingRepo.save(booking);
	}
	
	public List<Booking> getBookings(){
		return bookingRepo.findAll();
	}
	
	public Optional<Booking> getBookingById(Integer id){
		return bookingRepo.findById(id);
	}
	
	public Booking updateBooking(Booking booking) {
		return bookingRepo.save(booking);
	}
	public List<Booking> getBookingByFlightId(Integer id){
		return bookingRepo.findByFlightId(id);
	}
	
	public void deleteBooking(Integer id) {
		bookingRepo.deleteById(id);
	}
	
	public List<Booking> getBookingBybookingDate(LocalDateTime bookingDate){
		return bookingRepo.findByBookingDate(bookingDate);
	}
	
	public List<Booking> getBookingBybookingStatus(BookingStatus status){
		return bookingRepo.findByStatus(status);
	}
}
