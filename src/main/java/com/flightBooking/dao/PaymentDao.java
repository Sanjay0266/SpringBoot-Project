package com.flightBooking.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import com.flightBooking.entity.Payment;
import com.flightBooking.entity.PaymentMode;
import com.flightBooking.entity.PaymentStatus;
import com.flightBooking.exception.NoRecordAvailableException;
import com.flightBooking.repository.PaymentRepository;

@Repository
public class PaymentDao {

	@Autowired
	private PaymentRepository paymentRepository;
	
	public Payment recordPayment(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public List<Payment> recordAllPayment(List<Payment> payment) {
		return paymentRepository.saveAll(payment);
	}
	
	public List<Payment> getAllPayment(List<Payment> payment){
		return paymentRepository.findAll();
	}
	
	public Optional<Payment> getPaymentById(Integer id){
		return paymentRepository.findById(id);
	}
	
	public List<Payment> getPaymentByStatus(PaymentStatus status){
		return paymentRepository.findByStatus(status);
	}
	
	public List<Payment> getPaymentWhereAmountIsGreaterThanParticularValue(Double amount){
		return paymentRepository.findByAmountGreaterThan(amount);
	}
	
	public List<Payment> getPaymentByModeOfTransaction(PaymentMode mode){
		return paymentRepository.findByMode(mode);
	}
	
	public Payment updatePaymentStatus(Payment payment) {
		return paymentRepository.save(payment);
	}
	
	public Page<Payment> getPaymentByPaginationAndSorting(Integer pageNumber, Integer pageSize, String field){
		Page<Payment> payments = paymentRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field)));
		
		if(!payments.isEmpty()) {
			return payments;
		}
		else {
			throw new NoRecordAvailableException("No Payment record in DB");
		}
	}
}
