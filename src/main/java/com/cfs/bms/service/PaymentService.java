package com.cfs.bms.service;

import com.cfs.bms.dto.PaymentDto;
import com.cfs.bms.model.Payment;
import com.cfs.bms.repository.PaymentRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class PaymentService {


    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository)
    {
        this.paymentRepository=paymentRepository;
    }

    @Transactional
    public PaymentDto createpayment(PaymentDto paymentDto)
    {
      Payment payment = new Payment();
      payment.setTransactionId(paymentDto.getTransactionId());
      payment.setAmount(paymentDto.getAmount());
      payment.setPaymentMethod(paymentDto.getPaymentMethod());
      payment.setPaymentTime(paymentDto.getPaymentTime());
      payment.setStatus(paymentDto.getStatus());

      Payment saved = paymentRepository.save(payment);

      return mapToDto(saved);

    }

    public PaymentDto getByTransactionId(String transactionId)
    {
        Payment payment = paymentRepository.findByTransactionId(transactionId)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Transaction Not Found"));

        return mapToDto(payment);
    }

    private PaymentDto mapToDto(Payment payment)
    {
        PaymentDto paymentDto = new PaymentDto();
        paymentDto.setId(payment.getId());
        paymentDto.setAmount(payment.getAmount());
        paymentDto.setPaymentMethod(payment.getPaymentMethod());
        paymentDto.setTransactionId(payment.getTransactionId());
        paymentDto.setPaymentTime(payment.getPaymentTime());
        paymentDto.setStatus(payment.getStatus());

        return paymentDto;

    }


    private Payment mapToEntity(PaymentDto paymentDto)
    {
        Payment payment  = new Payment();
        payment.setId(paymentDto.getId());
        payment.setTransactionId(paymentDto.getTransactionId());
        payment.setPaymentTime(paymentDto.getPaymentTime());
        payment.setPaymentMethod(paymentDto.getPaymentMethod());
        payment.setStatus(paymentDto.getStatus());

        return  payment;
    }

}
