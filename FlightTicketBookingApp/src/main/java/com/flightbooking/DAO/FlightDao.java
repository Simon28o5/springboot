package com.flightbooking.DAO;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightbooking.Repository.FlightRepo;
import com.flightbooking.entity.Flight;
@Repository
public class FlightDao {
	
	@Autowired
	private FlightRepo flightrepo;
	
	public Flight addFlight(Flight flight) {
		return flightrepo.save(flight);
	}
	
	public List<Flight> getAllFlights(){
		return flightrepo.findAll();
	}
	
	public Optional<Flight> getById(Integer id) {
		return flightrepo.findById(id);
	}
	
	public List<Flight> getFlightBySourceAnddestiny(String source,String destination) {
		return flightrepo.findBySourceAndDestination(source, destination);
	}
	
	public List<Flight> getFlightByAirline(String airline) {
		return flightrepo.findByAirline(airline);
	}
	
	public Flight updateFlight(Flight flight) {
		return flightrepo.save(flight);
	}
	
	public void deleteFlight(Integer id) {
		flightrepo.deleteById(id);
	}
	public Page<Flight> getPaginationAndSort(Integer pageNumber,Integer pageSize,String field)
	{
		return flightrepo.findAll(PageRequest.of(pageNumber, pageSize,Sort.by(field).ascending()));
	}
}
