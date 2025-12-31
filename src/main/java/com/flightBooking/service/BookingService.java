package com.flightBooking.service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.flightBooking.dao.BookingDao;
import com.flightBooking.dao.FlightDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Flight;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class BookingService {
	
	@Autowired
	private BookingDao bookingDao;
	
	@Autowired
	private FlightDao flightDao;
	
	@Transactional
	public ResponseEntity<ResponseStructure<Booking>> createBooking(Booking booking) {
		ResponseStructure<Booking> response = new ResponseStructure<>();

		if (booking.getFlight() == null || booking.getFlight().getId() == null) {
			throw new IdNotFoundException("Flight ID is required to create a booking.");
		}

		Optional<Flight> flightOpt = flightDao.getFlightById(booking.getFlight().getId());
		if (flightOpt.isEmpty()) {
			throw new IdNotFoundException("Flight not found for ID: " + booking.getFlight().getId());
		}

		booking.setFlight(flightOpt.get());
		if(booking.getPassengers() == null || booking.getPassengers().isEmpty())
		{
			throw new NoRecordAvailableException("For booking passenger must be passed must be there");
		}
		if (booking.getPassengers() != null && !booking.getPassengers().isEmpty()) {
			for (Passenger passenger : booking.getPassengers()) {
				passenger.setBooking(booking);
			}
		}
		int numberOfPassenger = booking.getPassengers().size();
		double ticketPrice = booking.getFlight().getPrice();
		if(booking.getPayment() == null)
		{
			throw new IdNotFoundException("Payment details are required for booking.");
		}
		booking.getPayment().setAmount(numberOfPassenger * ticketPrice);
		booking.getPayment().setPaymentDate(LocalDateTime.now());
		booking.getPayment().setBooking(booking);

		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Booking created successfully.");
		response.setData(bookingDao.createBooking(booking));

		return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("Booking records found successfully");
		response.setData(bookingDao.getAllBookings());
		
		return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.FOUND);
		
	}
	
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(Integer id){
		
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Id :" + id + "retrieved successfully");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Booking Id :" + id + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(Integer flightId){
		List<Booking> bookings = bookingDao.getBookingByFlightId(flightId);
		
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if(!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking of Flight Id :" + flightId + "retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Booking of Flight Id :" + flightId + "does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(LocalDateTime date){
		List<Booking> bookings = bookingDao.getBookingByDate(date);
		
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if(!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking record Date :" + date + " retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Booking record Date :" + date + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(BookingStatus status){
		List<Booking> bookings = bookingDao.getBookingByStatus(status);
		
		ResponseStructure<List<Booking>> response = new ResponseStructure<List<Booking>>();
		if(!bookings.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking record status : " + status + " retrieved successfully");
			response.setData(bookings);
			
			return new ResponseEntity<ResponseStructure<List<Booking>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Booking record status : " + status + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(Integer id){
		List<Passenger> passengers = bookingDao.getAllPassengersInABooking(id);
		
		ResponseStructure<List<Passenger>> response = new ResponseStructure<List<Passenger>>();
		if(!passengers.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passengers record with booking Id : " + id + " retrieved Successfully");
			response.setData(passengers);
			
			return new ResponseEntity<ResponseStructure<List<Passenger>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Passengers record with booking Id :" + id + "does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPaymentDetailsOfABooking(Integer id){
		List<Payment> payments = bookingDao.getAllPaymentdetailsOfABooking(id);
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		if(!payments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record for Booking Id : " + id + " retrieved successfully" );
			response.setData(payments);
			
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Payment record for Booking Id : " + id + " retrieved successfully");
		}
	}
	
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(Integer id, BookingStatus status){
		ResponseStructure<Booking> response = new ResponseStructure<Booking>();
		if(id==null) {
			throw new IdNotFoundException("Id must be passed to update");
		}
		
		Optional<Booking> opt = bookingDao.getBookingById(id);
		if(opt.isPresent()) {
			Booking booking = opt.get();
			booking.setStatus(status);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking Status record with Id :" + id + "updated successfully");
			response.setData(bookingDao.updateBookingStatus(booking));
			
			return new ResponseEntity<ResponseStructure<Booking>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Booking Status record with id :" + id +"does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<String>> deleteBooking(Integer id){
		
		Optional<Booking> opt = bookingDao.getBookingById(id);
		ResponseStructure<String> response = new ResponseStructure<String>();
		if(opt.isPresent()) {
			bookingDao.deleteBooking(id);
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Booking record with Id :" + id + " deleted succesfully");
			response.setData("Success");
			
			return new ResponseEntity<ResponseStructure<String>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Booking record with id :" + id +"does not exist");
		}
	}
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		ResponseStructure<Page<Booking>> response = new ResponseStructure<Page<Booking>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Booking record is retrieved");
		response.setData(bookingDao.getBookingByPaginationAndSorting(pageNumber, pageSize, field));
		
		return new ResponseEntity<ResponseStructure<Page<Booking>>>(response, HttpStatus.OK);
	}
}
