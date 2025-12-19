package com.cfs.bms.service;

import com.cfs.bms.dto.ScreenDto;
import com.cfs.bms.dto.TheaterDto;
import com.cfs.bms.model.Screen;
import com.cfs.bms.model.Theater;
import com.cfs.bms.repository.ScreenRepository;
import com.cfs.bms.repository.TheaterRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScreenService {

    private final ScreenRepository screenRepository;

    private final TheaterRepository theaterRepository;

    public ScreenService(ScreenRepository screenRepository , TheaterRepository theaterRepository)
    {
        this.screenRepository=screenRepository;
        this.theaterRepository=theaterRepository;
    }

    public ScreenDto createScreen(ScreenDto screenDto)
    {
        Theater theater=theaterRepository.findById(screenDto.getTheater().getId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Theater Not Found"));

        Screen screen = new Screen();
        screen.setName(screenDto.getName());
        screen.setTotalSeats(screenDto.getTotalSeats());
        screen.setTheater(theater);

        Screen saved= screenRepository.save(screen);
        return mapToDto(saved);
    }

    public List<ScreenDto> getScreensByTheater(Long theaterId)
    {
        List<Screen> screens =screenRepository.findByTheaterId(theaterId);
        if(screens.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Screen Not Found");
        }

        return screens.stream()
                .map(this:: mapToDto)
                .collect(Collectors.toList());
    }

    public ScreenDto mapToDto(Screen screen)
    {
        ScreenDto screenDto=new ScreenDto();
        screenDto.setId(screen.getId());
        screenDto.setName(screen.getName());
        screenDto.setTotalSeats(screen.getTotalSeats());

        TheaterDto theaterDto = new TheaterDto();
        theaterDto.setId(screen.getTheater().getId());
        theaterDto.setName(screen.getTheater().getName());
        theaterDto.setAddress(screen.getTheater().getAddress());
        theaterDto.setCity(screen.getTheater().getCity());
        theaterDto.setTotalScreens(screen.getTheater().getTotalScreens());
        screenDto.setTheater(theaterDto);

        return screenDto;

    }
}
