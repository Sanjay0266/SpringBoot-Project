package com.flightBooking.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.flightBooking.dao.PaymentDao;
import com.flightBooking.dto.ResponseStructure;
import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentMode;
import com.flightBooking.entity.PaymentStatus;
import com.flightBooking.exception.IdNotFoundException;
import com.flightBooking.exception.NoRecordAvailableException;

@Service
public class PaymentService {

	@Autowired
	private PaymentDao paymentDao;
	
	public ResponseEntity<ResponseStructure<Payment>> recordPayment(Payment payment){
		
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Payment record saved");
		response.setData(paymentDao.recordPayment(payment));
		
		return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> recordAllPayment(List<Payment> payment){
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.CREATED.value());
		response.setMessage("Payment record saved");
		response.setData(paymentDao.recordAllPayment(payment));
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getAllPayment(List<Payment> payment){
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		response.setStatusCode(HttpStatus.FOUND.value());
		response.setMessage("All payment record fetch successfully");
		response.setData(paymentDao.getAllPayment(payment));
		
		return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<Payment>> getPaymentById(Integer id){
		
		Optional<Payment> opt = paymentDao.getPaymentById(id);
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record with Id :" + id + " retrieved successfully");
			response.setData(opt.get());
			
			return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.OK);
		}
		else {
			throw new IdNotFoundException("Payment record with Id :" + id + " does not successfully");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByStatus(PaymentStatus status){
		List<Payment> payments = paymentDao.getPaymentByStatus(status);
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		if(!payments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payment record with Status + " + status + " retrieved Successfully");
			response.setData(payments);
			
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Payment record with Status :" + status + " retrieved Successfully");
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentWhereAmountIsGreaterThanParticularValue(Double amount){
		List<Payment> payments = paymentDao.getPaymentWhereAmountIsGreaterThanParticularValue(amount);
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		if(!payments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payments  with amount greater than: " + amount + " retrieved successfully");
			response.setData(payments);
			
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException(" No Payments  with amount greater than: " + amount );
		}
	}
	
	public ResponseEntity<ResponseStructure<List<Payment>>> getPaymentByModeOfTransaction(PaymentMode mode){
		List<Payment> payments = paymentDao.getPaymentByModeOfTransaction(mode);
		
		ResponseStructure<List<Payment>> response = new ResponseStructure<List<Payment>>();
		if(!payments.isEmpty()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Payments record with Mode of Transaction : " + mode + " retrieved successfully");
			response.setData(payments);
			
			return new ResponseEntity<ResponseStructure<List<Payment>>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException(" No Payments record with Mode of transaction : " + mode );
		}
	}
	
	public ResponseEntity<ResponseStructure<Payment>> updatePaymentStatus(Payment payment){
		ResponseStructure<Payment> response = new ResponseStructure<Payment>();
		if(payment.getId()==null) {
			throw new IdNotFoundException("Id must be passed to Update");
		}
		
		Optional<Payment> opt = paymentDao.getPaymentById(payment.getId());
		if(opt.isPresent()) {
			response.setStatusCode(HttpStatus.OK.value());
			response.setMessage("Passenger record with id : "+payment.getId() + "updated Successfully");
			response.setData(paymentDao.updatePaymentStatus(payment));
			
			return new ResponseEntity<ResponseStructure<Payment>>(response, HttpStatus.OK);
		}
		else {
			throw new NoRecordAvailableException("Passenger record with id : "+payment.getId() + " does not exist");
		}
	}
	
	public ResponseEntity<ResponseStructure<Page<Payment>>> getPaymentByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		
		ResponseStructure<Page<Payment>> response = new ResponseStructure<Page<Payment>>();
		response.setStatusCode(HttpStatus.OK.value());
		response.setMessage("Payment record is retrieved");
		response.setData(paymentDao.getPaymentByPaginationAndSorting(pageNumber, pageSize, field));
		
		return new ResponseEntity<ResponseStructure<Page<Payment>>>(response, HttpStatus.OK);
	}
}
