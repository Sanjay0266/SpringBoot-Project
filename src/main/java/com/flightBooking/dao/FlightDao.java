package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.entity.Flight;
import com.flightBooking.repository.FlightRepository;

@Repository
public class FlightDao {
	 
	@Autowired
	private FlightRepository flightRepository;
	
	public Flight addFlight(Flight flight) {
		return flightRepository.save(flight);
	}
	
	public List<Flight> addAllFlights(List<Flight> flight){
		return flightRepository.saveAll(flight);
	}
	
	public List<Flight> getAllFlights(List<Flight> flight){
		return flightRepository.findAll();
	}
	
	public Optional<Flight> getFlightById(Integer id) {
		return flightRepository.findById(id);
	}
	
	public List<Flight> getFlightsBySourceAndDestination(String source, String destination){
		return flightRepository.getFlightsBySourceAndDestination(source, destination);
	}
	
	public List<Flight> getFlightsByAirline(String airline){
		return flightRepository.getFlightsByAirline(airline);
	}
	
	public Flight updateFlight(Flight flight) {
		return flightRepository.save(flight);
	}
	
	public void deleteFlight(Integer id) {
		 flightRepository.deleteById(id);
	}
	
	public Page<Flight> getFlightsByPaginationAndSorting( int pageNumber, int pageSize, String field){
		Page<Flight> flights = flightRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).descending()));
		
		if(!flights.isEmpty()) {
			return flights;
		}
		else {
			throw new NoRecordAvailableException("No record in DB");
		}
	}
}
