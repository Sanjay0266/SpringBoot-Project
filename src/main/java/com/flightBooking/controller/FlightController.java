package com.flightBooking.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Flight;
import com.flightBooking.service.FlightService;


@RestController
@RequestMapping("/flight")
public class FlightController {
	
	@Autowired
	private FlightService flightService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Flight>> addFlight(@RequestBody Flight flight){
		return flightService.addFlight(flight);
	}
	
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Flight>>> addAllFlights(@RequestBody List<Flight> flight){
		return flightService.addAllFlights(flight);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Flight>>> getAllFlights(@RequestBody List<Flight> flight){
		return flightService.getAllFlights(flight);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Flight>> getFlightById(@PathVariable Integer id){
		return flightService.getFlightById(id);
	}
	
	@GetMapping("/source/{source}/{destination}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsBySourceAndDestination(@PathVariable String source, @PathVariable String destination){
		return flightService.getFlightsBySourceAndDestination(source, destination);
	}
	
	@GetMapping("/air/{airline}")
	public ResponseEntity<ResponseStructure<List<Flight>>> getFlightsByAirline(@PathVariable String airline){
		return flightService.getFlightsByAirline(airline);
	}
	
	@PutMapping
	public ResponseEntity<ResponseStructure<Flight>> updateFlight(@RequestBody Flight flight){
		return flightService.updateFlight(flight);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteFlight(@PathVariable Integer id){
		return flightService.deleteFlight(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Flight>>> getFlightsByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
		return flightService.getFlightsByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
