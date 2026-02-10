package com.flightbooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.Service.FlightService;
import com.flightbooking.entity.Flight;

@RestController
@RequestMapping("/flight")
public class FlightController {
	@Autowired
	private FlightService flightservice;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight  flight){
		return flightservice.addFlight(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getflights(){
		return flightservice.getFlights();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id){
		return flightservice.getFlightid(id); 
	}
	
	@GetMapping("/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(@PathVariable String source,@PathVariable String destination){
		return flightservice.getBySourceAndDestination(source, destination);
	}
	
	@GetMapping("/airline/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(@PathVariable String airline){
		return flightservice.getByAirline(airline);
	}
	
	@GetMapping("/update")
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight){
		return flightservice.addFlight(flight);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteflight(@PathVariable int id){
		return flightservice.deleteFlight(id);
	}
	
	@GetMapping("/sortedpages/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Flight>>> pagesortFlight(@PathVariable Integer pageNumber,@PathVariable Integer pageSize,@PathVariable String field){
		return flightservice.getflightByPagination(pageNumber, pageSize, field);
	}

}
