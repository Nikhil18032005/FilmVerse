package com.cfs.bms.controller;

import com.cfs.bms.dto.ShowDto;
import com.cfs.bms.dto.ShowSeatDto;
import com.cfs.bms.service.ShowSeatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/showseats")
public class ShowSeatController {


    private final ShowSeatService showSeatService;

    public ShowSeatController(ShowSeatService showSeatService)
    {
        this.showSeatService=showSeatService;
    }

    @PostMapping
    public ResponseEntity<ShowSeatDto> createShowSeat(@RequestBody ShowSeatDto showSeatDto)
    {
        ShowSeatDto create = showSeatService.createShowSeat(showSeatDto);
        return ResponseEntity.ok(create);
    }

    @GetMapping("/show/{showId}")
    public ResponseEntity<List<ShowSeatDto>> getByShowId(@PathVariable Long showId)
    {
        List<ShowSeatDto> showSeat = showSeatService.getByShowId(showId);
        return ResponseEntity.ok(showSeat);
    }

    @GetMapping("/show/{showId}/status/{status}")
    public ResponseEntity<List<ShowSeatDto>> getByShowIdAndStatus(@PathVariable Long showId , @PathVariable String status)
    {
        List<ShowSeatDto> showSeatDtos = showSeatService.getByShowIdAndStatus(showId , status);
        return ResponseEntity.ok(showSeatDtos);
    }



}
