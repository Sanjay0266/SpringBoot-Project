package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Passenger;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.PassengerRepository;

@Repository
public class PassengerDao {
	
	@Autowired
	private PassengerRepository passengerRepository;
	
	public Passenger addPassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> addAllPassengers(List<Passenger> passenger){
		return passengerRepository.saveAll(passenger);
	}
	
	public List<Passenger> getAllPassenger(List<Passenger> passenger){
		return passengerRepository.findAll();
	}
	
	public Optional<Passenger> getPassengerById(Integer id){
		return passengerRepository.findById(id);
	}
	
	public Passenger updatePassenger(Passenger passenger) {
		return passengerRepository.save(passenger);
	}
	
	public List<Passenger> getPassengerByContactNumber(Long contactNumber){
		return passengerRepository.getPassengerByContactNumber(contactNumber);
	}
	
	public Page<Passenger> getPassengerByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		Page<Passenger> passengers = passengerRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
		if(!passengers.isEmpty()) {
			return passengers;
		}
		else {
			throw new NoRecordAvailableException("No Record in DB");
		}
	}
}
