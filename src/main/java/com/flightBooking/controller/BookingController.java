package com.flightBooking.controller;

import java.time.LocalDateTime;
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
import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.service.BookingService;

@RestController
@RequestMapping("/booking")
public class BookingController {
	
	@Autowired
	private BookingService bookingService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Booking>> createBooking(@RequestBody Booking booking){
		return bookingService.createBooking(booking);
	}
	
	@GetMapping
	public ResponseEntity<ResponseStructure<List<Booking>>> getAllBookings(){
		return bookingService.getAllBookings();
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ResponseStructure<Booking>> getBookingById(@PathVariable Integer id){
		return bookingService.getBookingById(id);
	}
	
	@GetMapping("/flight/{flightId}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByFlightId(@PathVariable Integer flightId){
		return bookingService.getBookingByFlightId(flightId);
	}
	
	@GetMapping("/date/{date}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByDate(@PathVariable LocalDateTime date){
		return bookingService.getBookingByDate(date);
	}
	
	@GetMapping("/status/{status}")
	public ResponseEntity<ResponseStructure<List<Booking>>> getBookingByStatus(@PathVariable BookingStatus status){
		return bookingService.getBookingByStatus(status);
	}
	
	@GetMapping("/id/{id}")
	public ResponseEntity<ResponseStructure<List<Passenger>>> getAllPassengersInABooking(@PathVariable Integer id){
		return bookingService.getAllPassengersInABooking(id);
	}
	
	@GetMapping("/paymentid/{id}")
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentDetailsOfABooking(@PathVariable Integer id){
		return bookingService.getAllPaymentDetailsOfABooking(id);
	}
	
	@PutMapping("/{id}/{status}")
	public ResponseEntity<ResponseStructure<Booking>> updateBookingStatus(@PathVariable Integer id, @PathVariable BookingStatus status){
		return bookingService.updateBookingStatus(id, status);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<ResponseStructure<String>> deleteBookingEntity(@PathVariable Integer id){
		return bookingService.deleteBooking(id);
	}
	
	@GetMapping("/page/{pageNumber}/{pageSize}/{field}")
	public ResponseEntity<ResponseStructure<Page<Booking>>> getBookingByPaginationAndSorting(@PathVariable int pageNumber, @PathVariable int pageSize, @PathVariable String field){
		return bookingService.getBookingByPaginationAndSorting(pageNumber, pageSize, field);
	}
}
