package com.flightbooking.Service;

import java.awt.print.PageFormat;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.graphql.GraphQlProperties.Http;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightbooking.DAO.FlightDao;
import com.flightbooking.DTO.ResponseStructure;
import com.flightbooking.entity.Flight;


import com.flightbooking.Exception.*;


@Service
public class FlightService {
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight) {
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		response.setData(flightDao.addFlight(flight));
		response.setMessage("Flight added sucessfully");
		response.setStatusCode(HttpStatus.CREATED.value());
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlights(){
		ResponseStructure<List<Flight>> response= new ResponseStructure<List<Flight>>();
		response.setData(flightDao.getAllFlights());
		response.setMessage("Fetched all flights");
		response.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightid(int id){
		Optional<Flight> opt=flightDao.getById(id);
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		if(opt.isPresent())
		{
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("book record retrieved");
			response.setData(opt.get());
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED) ;
		}
		else
		{
			throw new IdNotFoundException("invalid id ");
		}
	}
	
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getBySourceAndDestination(String source,String destination){
		List<Flight> flights =flightDao.getFlightBySourceAnddestiny(source, destination);
		if(!flights.isEmpty()) {
		ResponseStructure<List<Flight>> response =new ResponseStructure<List<Flight>>();
		response.setData(flightDao.getFlightBySourceAnddestiny(source,destination));
		response.setMessage("Fetched all flights by Source and destination");
		response.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("Records by source:"+source+"and destination:"+destination+"not available");
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getByAirline(String airline){
		List<Flight> flights =flightDao.getFlightByAirline(airline);
		if(!flights.isEmpty()) {
		ResponseStructure<List<Flight>> response =new ResponseStructure<List<Flight>>();
		response.setData(flightDao.getFlightByAirline(airline));
		response.setMessage("Fetched all flights by Source and destination");
		response.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.OK);
		}
		else
			throw new NoRecordAvailableException("Records by airline:"+airline+" not available");
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight){
		ResponseStructure<Flight> response=new ResponseStructure<Flight>();
		if(flight.getId() !=0)//check first if id is null or not
		{
			throw new IdNotFoundException("invalid id ");
		}
			Optional<Flight> opt=flightDao.getById(flight.getId());
			if(opt.isPresent())
			{
				response.setStatusCode(HttpStatus.OK.value());
				response.setMessage("book record with id:"+flight.getId());
				response.setData(flightDao.addFlight(flight));
				return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED) ;
				
			}
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED) ;
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteFlight(int id){
		Optional<Flight> opt=flightDao.getById(id);
		ResponseStructure<String> response=new ResponseStructure<String>();
		if(opt.isPresent())
		{
			flightDao.deleteFlight(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("flight record with id:"+id+"deleted successfully");
			response.setData("success");
			return new ResponseEntity<ResponseStructure<String>>(response,HttpStatus.CREATED) ;
			
		}
		else 
			
			throw new IdNotFoundException("invalid id ");
	}
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getflightByPagination(Integer pageNumber,Integer pageSize,String field ){
		ResponseStructure<Page<Flight>> response =new ResponseStructure<Page<Flight>>();
		response.setData(flightDao.getPaginationAndSort(pageNumber, pageSize, field));
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("sucessfully fetched records by pagination and sorting");
		
		return new ResponseEntity<ResponseStructure<Page<Flight>>>(response,HttpStatus.OK);
	}
}
