package com.flightBooking.dao;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Booking;
import com.flightBooking.entity.BookingStatus;
import com.flightBooking.entity.Passenger;
import com.flightBooking.entity.Payment;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.BookingRepository;

@Repository
public class BookingDao {
	
	@Autowired
	private BookingRepository bookingRepository;
	
	// saving the booking record
	public Booking createBooking(Booking booking) {
		return bookingRepository.save(booking);
	}
	
	// fetch the booking record
	public List<Booking> getAllBookings(){
		return bookingRepository.findAll();
	}
	
	// fetch the booking record by id
	public Optional<Booking> getBookingById(Integer id){
		return bookingRepository.findById(id);
	}
	
	//fetch the booking record by flight id
	public List<Booking> getBookingByFlightId(Integer flightId){
		return bookingRepository.findByFlightId(flightId);
	}
	
	// get the booking record by using date
	public List<Booking> getBookingByDate(LocalDateTime date){
		return bookingRepository.findByBookingDate(date);
	}
	
	// get the booking record by using booking status
	public List<Booking> getBookingByStatus(BookingStatus status){
		return bookingRepository.findByStatus(status);
	}
	
	//get all passengers in a booking
	public List<Passenger> getAllPassengersInABooking(Integer id){
		return bookingRepository.getAllPassengersInABooking(id);
	}
	
	//get payment details in booking
	public List<Payment> getAllPaymentdetailsOfABooking(Integer id){
		return bookingRepository.getPaymentDetailsOfABooking(id);
	}
	
	//update booking status
	public Booking updateBookingStatus(Booking booking) {
		return bookingRepository.save(booking);
	}
	
	//delete booking
	public void deleteBooking(Integer id) {
		 bookingRepository.deleteById(id);
	}
	
	//pagination and sorting
	public Page<Booking> getBookingByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		Page<Booking> bookings = bookingRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
		
		if(!bookings.isEmpty()) {
			return bookings;
		}
		else {
			throw new NoRecordAvailableException("No Booking Record in DB");
		}
	}
}
