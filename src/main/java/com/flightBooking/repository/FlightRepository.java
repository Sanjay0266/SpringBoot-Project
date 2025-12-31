package com.flightBooking.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.flightBooking.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Integer> {
	
	List<Flight> getFlightsBySourceAndDestination(String source, String destination);
	
	List<Flight> getFlightsByAirline(String airline);
	
}
