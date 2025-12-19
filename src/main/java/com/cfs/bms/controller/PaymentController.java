package com.cfs.bms.controller;

import com.cfs.bms.dto.PaymentDto;
import com.cfs.bms.repository.PaymentRepository;
import com.cfs.bms.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "")
public class PaymentController {


    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService)
    {
        this.paymentService=paymentService;
    }

    @PostMapping
    public ResponseEntity<PaymentDto> createPayment(@RequestBody PaymentDto paymentDto)
    {
        PaymentDto create = paymentService.createpayment(paymentDto);
        return ResponseEntity.ok(create);
    }

    public ResponseEntity<PaymentDto> getByTransactionId(@PathVariable String transactionId)
    {
        PaymentDto paymentDto = paymentService.getByTransactionId(transactionId);
        return ResponseEntity.ok(paymentDto);
    }
}
