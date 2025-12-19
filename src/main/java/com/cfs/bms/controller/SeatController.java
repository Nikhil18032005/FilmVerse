package com.cfs.bms.controller;

import com.cfs.bms.dto.SeatDto;
import com.cfs.bms.service.SeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@CrossOrigin(origins = "")
public class SeatController {


    private final SeatService seatService;

    public SeatController(SeatService seatService)
    {
        this.seatService=seatService;
    }

    @PostMapping
    public ResponseEntity<SeatDto> createSeat(@RequestBody SeatDto seatDto)
    {
        SeatDto create = seatService.createSeat(seatDto);
        return new ResponseEntity<>(create, HttpStatus.CREATED);

    }

    @GetMapping("/{id}")
    public ResponseEntity<SeatDto> getSeatById(@PathVariable Long id) {

        return ResponseEntity.ok(seatService.getSeatById(id));
    }

    @GetMapping("/number/{seatnumber}")
    public ResponseEntity<SeatDto> getSeatByNumber(@PathVariable String seatNumber) {

        return ResponseEntity.ok(seatService.getSeatByNumber(seatNumber));
    }

    @GetMapping("/type/{seatType}")
    public ResponseEntity<List<SeatDto>> getSeatByType(@PathVariable String seatType) {

        return ResponseEntity.ok(seatService.getSeatsByType(seatType));
    }

    public ResponseEntity<List<SeatDto>> getAllSeats()
    {
        List<SeatDto> seats = seatService.getAllSeats();
        return ResponseEntity.ok(seats);
    }




}
