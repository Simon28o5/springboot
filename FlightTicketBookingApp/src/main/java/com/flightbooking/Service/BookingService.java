package com.flightbooking.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.BookingDao;
import com.flightbooking.DAO.FlightDao;
import com.flightbooking.DTO.BookingStatus;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Exception.IdNotFoundException;
import com.flightbooking.Exception.NoRecordAvailableException;
import com.flightbooking.entity.Booking;
import com.flightbooking.entity.Flight;
import com.flightbooking.entity.Passenger;

@Service
public class BookingService {

	@Autowired
	private BookingDao bookingDao;

	@Autowired
	private FlightDao flightdao;

	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		Booking savedbook;

		Optional<Flight> opt = flightdao.getById(booking.getFlight().getId());
		Flight flight;

		if (opt.isPresent()) {
			flight = opt.get();
			bookingDao.createBooking(booking);
		} else
			throw new NoRecordAvailableException("Flight Record doesn't exist");

		// Calculate total amount based on flight price and number of passengers
		if (booking.getPassenger() != null && !booking.getPassenger().isEmpty()) {
			int numberOfPassengers = booking.getPassenger().size();
			Double flightPrice = flight.getPrice();
			Double totalAmount = numberOfPassengers * flightPrice;

			// Set the calculated amount in payment
			if (booking.getPayment() != null) {
				booking.getPayment().setTotalAmount(totalAmount);
				booking.getPayment().setBooking(booking);
			} else {
				throw new RuntimeException("Payment information is required");
			}
		} else {
			throw new RuntimeException("At least one passenger is required");
		}

		// Set bidirectional relationships for passengers
		for (Passenger passenger : booking.getPassenger()) {
			passenger.setBooking(booking);
		}

		savedbook = bookingDao.createBooking(booking);
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Booking Record Saved");
		response.setData(savedbook);

		return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getAll() {
		List<Booking> savedBook = bookingDao.getBookings();
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if (savedBook != null) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Records Are Fetched Succesfully");
			response.setData(savedBook);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("Booking Records are not available");
		}
	}

	public ResponseEntity<ResponseStructure<Booking>> getById(Integer id) {
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		if (id == null) {
			response.setStatusCode(HttpStatus.NOT_FOUND.value());
			response.setMessage("Id Value Must be Passed");
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.NOT_FOUND);
		}
		if (opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Record Fetched SuccessFully for the id  " + id);
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("Booking Record Not Found Since Id is Invalid");
		}
	}

	public ResponseEntity<ResponseStructure<Booking>> updateBooking(Booking b) {
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		if (b.getId() == null)
			throw new IdNotFoundException("Can't Update Booking Record Since Id is Not Exist in DB");

		Optional<Booking> opt = bookingDao.getBookingById(b.getId());

		if (opt.isPresent()) {
			Optional<Flight> fli = flightdao.getById(b.getFlight().getId());
			Flight flight;

			if (opt.isPresent()) {
				flight = fli.get();
				b.setFlight(flight);
			} else
				throw new NoRecordAvailableException("Flight Record is Not Found");

			if (b.getPassenger() != null && !b.getPassenger().isEmpty()) {
				int numberOfPassengers = b.getPassenger().size();
				Double flightPrice = flight.getPrice();
				Double totalAmount = numberOfPassengers * flightPrice;

				// Set the calculated amount in payment
				if (b.getPayment() != null) {
					b.getPayment().setTotalAmount(totalAmount);
					LocalDate ld = null;
					b.getPayment().setPaymentDate(ld.now());
					b.getPayment().setBooking(b);
				} else {
					throw new RuntimeException("Payment information is required");
				}
			} else {
				throw new RuntimeException("At least one passenger is required");
			}

			// Set bidirectional relationships for passengers
			for (Passenger passenger : b.getPassenger()) {
				passenger.setBooking(b);
			}

			LocalDateTime ld = null;
			b.setBookingDate(ld.now());

			bookingDao.updateBooking(b);
			response.setStatusCode(HttpStatus.CREATED.value());
			response.setMessage("Booking Record Updated SuccessFully for the id  " + b.getId());
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.CREATED);
		} else {
			throw new IdNotFoundException("Can't Update Booking Record Since Id is Not Exist in DB");

		}

	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer id) {
		List<Booking> bookings = bookingDao.getBookingByFlightId(id);
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if (bookings.size() > 0) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Records Are Fetched Succesfully");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("Booking Records can't be Fetched");
		}
	}

	public ResponseEntity<ResponseStructure<String>> deleteBoooking(Integer id) {
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<String> response = new ResponseStructure<String>();
		if (opt.isPresent()) {
			bookingDao.deleteBooking(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Record Deleted Succesfully");
			response.setData("Sucess");
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		} else {
			throw new IdNotFoundException("Booking Record Can't Delete since ID \"+id+\"  Not Exist in DB");

		}

	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime bookingDate) {
		List<Booking> bookings = bookingDao.getBookingBybookingDate(bookingDate);
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if (bookings.size() > 0) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Records Are Fetched Succesfully");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("Booking Records can't be Fetched");
		}
	}

	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status) {
		List<Booking> bookings = bookingDao.getBookingBybookingStatus(status);
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if (bookings.size() > 0) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Records Are Fetched Succesfully");
			response.setData(bookings);
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		} else {
			throw new NoRecordAvailableException("Booking Records can't be Fetched");
		}
	}

}

// User-Defined Methods

//
//
//public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerById(Integer id)
//{
//	List<Passenger> passengers = bdao.getPassengerById(id);
//	ResponseStructure<List<Passenger>> response=new ResponseStructure<List<Passenger>>();
//	if(passengers.size()>0)
//	{
//		response.setStatusCode(HttpStatus.OK.value());
//		response.setMessage("Passengers Records Are Fetched Succesfully");
//		response.setData(passengers);
//		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response,HttpStatus.OK);
//	}
//	else
//	{
//		throw new NoRecordavailableException("Passengers Records can't be Fetched");
//	}
//}
//
//public ResponseEntity<ResponseStructure<Payment>> getPayment(Integer id)
//{
//	Payment payment = bdao.getPayment(id);
//	ResponseStructure<Payment> response=new ResponseStructure<Payment>();
//	if(payment!=null)
//	{
//		response.setStatusCode(HttpStatus.OK.value());
//		response.setMessage("Payments Records Are Fetched Succesfully");
//		response.setData(payment);
//		return new ResponseEntity<ResponseStructure<Payment>>(response,HttpStatus.OK);
//	}
//	else
//	{
//		throw new NoRecordavailableException("Payments Records can't be Fetched");
//	}
//}
//
//public ResponseEntity<ResponseStructure<Page<Booking>>> getByPaginationAndSorting(Integer pageNumber,Integer pageSize,String field)
//{
//	Page<Booking> pages=bdao.getByPaginationAndSorting(pageNumber,pageSize,field);
//	ResponseStructure<Page<Booking>> response =new ResponseStructure<Page<Booking>>();
//	if(!pages.isEmpty())
//	{
//	response.setStatusCode(HttpStatus.OK.value());
//	response.setMessage("Booking Records Fetched");
//	response.setData(pages);
//	return new ResponseEntity<ResponseStructure<Page<Booking>>>(response,HttpStatus.OK);
//	}
//	else
//	{
//		throw new NoRecordavailableException("Booking Records can't be Fetched");
//	}
//}