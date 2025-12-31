package com.flightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightBooking.dao.PassengerDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Passenger;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class PassengerService {
	
	@Autowired
	private PassengerDao passengerDao;
	
	public ResponseEntity<ResponseStructure<Passenger>> addPassenger(Passenger passenger){
		
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Passenger record saved");
		response.setData(passengerDao.addPassenger(passenger));
		
		return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> addAllPassengers(List<Passenger> passenger){
		
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Passengers record saved");
		response.setData(passengerDao.addAllPassengers(passenger));
		
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassenger(List<Passenger> passenger){
		
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger record fetched successfully");
		response.setData(passengerDao.getAllPassenger(passenger));
		
		return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> getPassengerById(Integer id){
		
		Optional<Passenger> opt = passengerDao.getPassengerById(id);
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger record with Id :" + id + " retrieved successfully");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Passenger record with Id :" + id + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<Passenger>> updatePassenger(Passenger passenger){
		ResponseStructure<Passenger> response = new ResponseStructure<Passenger>();
		if(passenger.getId()==null) {
			throw new IdNotFoundException("ID must be passed to update");
		}
		Optional<Passenger> opt = passengerDao.getPassengerById(passenger.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger record with id : "+passenger.getId() + "updated Successfully");
			response.setData(passengerDao.updatePassenger(passenger));
			
			return new ResponseEntity<ResponseStructure<Passenger>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Passenger record with id : "+passenger.getId() + "does not exist");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getPassengerByContactNumber(Long contactNumber){
		List<Passenger> passengers = passengerDao.getPassengerByContactNumber(contactNumber);
		
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger record of ContactNumber + " + contactNumber + " retrieved Successfully");
			response.setData(passengers);
		
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Passenger record of ContactNumber + " + contactNumber + " does not exist");
		}
		
	}
	
	public ResponseEntity<ResponseStructure<Page<Passenger>>> getPassengerByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		ResponseStructure<Page<Passenger>> response = new ResponseStructure<Page<Passenger>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Passenger record is retrieved");
		response.setData(passengerDao.getPassengerByPaginationAndSorting(pageNumber, pageSize, field));
		
		return new ResponseEntity<ResponseStructure<Page<Passenger>>>(response, HttpStatus.OK);
	}
	
}
