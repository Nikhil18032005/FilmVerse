package com.cfs.bms.controller;

import com.cfs.bms.dto.ScreenDto;
import com.cfs.bms.service.ScreenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/screens")
@CrossOrigin(origins = "")
public class ScreenController {

    private final ScreenService screenService;

    public ScreenController(ScreenService screenService)
    {
        this.screenService=screenService;
    }

    @PostMapping
    public ResponseEntity<ScreenDto> createScreen(@RequestBody ScreenDto screenDto )
    {
        ScreenDto create = screenService.createScreen(screenDto);
        return new ResponseEntity<>(create, HttpStatus.CREATED);
    }

    @GetMapping("/theater/{theaterId}")
    public ResponseEntity<List<ScreenDto>> getScreenByTheater(@PathVariable Long theaterId)
    {
        List<ScreenDto> screen = screenService.getScreensByTheater(theaterId);
        return ResponseEntity.ok(screen);
    }
}
