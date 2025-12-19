package com.cfs.bms.controller;

import com.cfs.bms.dto.TheaterDto;
import com.cfs.bms.repository.TheaterRepository;
import com.cfs.bms.service.TheaterService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/theaters")
@CrossOrigin(origins = "")
public class TheaterController {


    private final TheaterService theaterService;

    public TheaterController(TheaterService theaterService)
    {
        this.theaterService=theaterService;
    }

    @PostMapping
    public ResponseEntity<TheaterDto> getTheaterById(@RequestBody TheaterDto theaterDto)
    {
        TheaterDto createdTheater = theaterService.createTheater(theaterDto);
        return new ResponseEntity<>(createdTheater, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TheaterDto> getTheaterById(@PathVariable Long id)
    {
        TheaterDto theaterDto = theaterService.getTheaterById(id);
        return ResponseEntity.ok(theaterDto);
    }

    @GetMapping
    public ResponseEntity<List<TheaterDto>> getAllTheaters()
    {
        List<TheaterDto> theaters = theaterService.getAllTheaters();
        return ResponseEntity.ok(theaters);
    }

    @GetMapping("/city/{city}")
    public ResponseEntity<List<TheaterDto>> getAllTheaterByCity(@PathVariable String city)
    {
        List<TheaterDto> theaterCity = theaterService.getAllTheatersByCity(city);
        return ResponseEntity.ok(theaterCity);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TheaterDto> updatedTheater(@PathVariable Long id , @RequestBody TheaterDto theaterDto)
    {
        TheaterDto update = theaterService.updatedTheater(id,theaterDto);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/theater/{theaterId}")
    public void deleteTheater(@PathVariable Long id)
    {
        theaterService.deleteTheater(id);
    }


}
