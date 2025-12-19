package com.cfs.bms.controller;

import com.cfs.bms.dto.ShowDto;
import com.cfs.bms.model.Show;
import com.cfs.bms.service.ShowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/shows")
@CrossOrigin(origins = "")
public class ShowController {


    private final ShowService showService;

    public ShowController(ShowService showService)
    {
        this.showService=showService;
    }

    @PostMapping
    private ResponseEntity<ShowDto> createShow(@RequestBody ShowDto showDto)
    {
        ShowDto createdShow = showService.createShow(showDto);
        return  new ResponseEntity<>(createdShow, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShowDto> getShowById(@PathVariable Long id)
    {
        ShowDto shows =  showService.getShowById(id);
        return ResponseEntity.ok(shows);
    }

    @GetMapping
    public ResponseEntity<List<ShowDto>> getAllShows()
    {
        List<ShowDto> shows =  showService.getAllShows();
        return ResponseEntity.ok(shows);
    }

    @GetMapping("/movie/{movieId}")
    public ResponseEntity<List<ShowDto>> getShowByMovie(@PathVariable Long movieId)
    {
        List<ShowDto> shows =  showService.getShowByMovie(movieId);
        return ResponseEntity.ok(shows);
    }

    @GetMapping("/movie/{movieId}/city/{city}")
    public ResponseEntity<List<ShowDto>> getShowByMovieAndCity(@PathVariable Long movieId , @PathVariable String city)
    {
        List<ShowDto> shows =  showService.getShowByMovieAndCity(movieId,city);
        return ResponseEntity.ok(shows);
    }

    @GetMapping("/datarange")
    public ResponseEntity<List<ShowDto>> getShowByDateRange(@RequestParam LocalDateTime startDate , @RequestParam LocalDateTime endDate)
    {
        List<ShowDto> shows =  showService.getShowByDateRange(startDate,endDate);
        return ResponseEntity.ok(shows);
    }

}
