package com.flightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.flightBooking.dao.FlightDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Flight;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class FlightService {
	
	@Autowired
	private FlightDao flightDao;
	
	public ResponseEntity<ResponseStructure<Flight>> addFlight(Flight flight){
		
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight records saved");
		response.setData(flightDao.addFlight(flight));
		
		return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> addAllFlights(List<Flight> flight){
		ResponseStructure<List<Flight>> response = new ResponseStructure<>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Flight records saved");
		response.setData(flightDao.addAllFlights(flight));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(List<Flight> flight){
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("All Flights record found");
		response.setData(flightDao.getAllFlights(flight));
		
		return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(Integer id){
		
		Optional<Flight> opt = flightDao.getFlightById(id);
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight record id :"+ id + "retrived");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Flight>>(response,HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Flight record with id :" + id +"does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(String source, String destination){
		List<Flight> flights = flightDao.getFlightsBySourceAndDestination(source, destination);
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flights records with source : " + source + " and destination " + destination + " retrieved Successfully");
			response.setData(flights);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Flights records with source : " + source + " and destination " + destination + "does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(String airline){
		List<Flight> flights = flightDao.getFlightsByAirline(airline);
		
		ResponseStructure<List<Flight>> response = new ResponseStructure<List<Flight>>();
		if(!flights.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight record of Airline + " + airline + " retrieved Successfully");
			response.setData(flights);
			
			return new ResponseEntity<ResponseStructure<List<Flight>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Flight record of Airline + " + airline + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(Flight flight){
		ResponseStructure<Flight> response = new ResponseStructure<Flight>();
		if(flight.getId()==null) {
			throw new IdNotFoundException("Id is passed to update");
		}
		
		Optional<Flight> opt = flightDao.getFlightById(flight.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight record with id : "+flight.getId() + "updated");
			response.setData(flightDao.updateFlight(flight));
			
			return new ResponseEntity<ResponseStructure<Flight>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Flight record with id : "+flight.getId() + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteFlight(Integer id){
	
		Optional<Flight> optional = flightDao.getFlightById(id);
		ResponseStructure<String> response = new ResponseStructure<String>();
		if(optional.isPresent()) {
			flightDao.deleteFlight(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Flight record with id : "+ id + "deleted Successfully");
			response.setData("Success");
			
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Flight id does not found");
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(int pageNumber, int pageSize, String field){
		ResponseStructure<Page<Flight>> response = new ResponseStructure<Page<Flight>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Flight record is retrieved");
		response.setData(flightDao.getFlightsByPaginationAndSorting(pageNumber, pageSize, field));
		
		return new ResponseEntity<ResponseStructure<Page<Flight>>>(response, HttpStatus.OK);
	}
}
