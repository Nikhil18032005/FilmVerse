package com.cfs.bms.service;

import com.cfs.bms.dto.ScreenDto;
import com.cfs.bms.dto.SeatDto;
import com.cfs.bms.model.Screen;
import com.cfs.bms.model.Seat;
import com.cfs.bms.repository.ScreenRepository;
import com.cfs.bms.repository.SeatRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SeatService {

    private final SeatRepository seatRepository;

    private final ScreenRepository screenRepository;

    public  SeatService(SeatRepository seatRepository , ScreenRepository screenRepository)
    {
        this.seatRepository=seatRepository;
        this.screenRepository= screenRepository;
    }

    public SeatDto createSeat(SeatDto seatDto)
    {
        Screen screen = screenRepository.findById(seatDto.getScreen().getId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Screen Not Found"));

        Seat seat=new Seat();
        seat.setSeatNumber(seatDto.getSeatNumber());
        seat.setSeatType(seatDto.getSeatType());
        seat.setBasePrice(seatDto.getBasePrice());
        seat.setScreen(screen);

        Seat saved = seatRepository.save(seat);
        return mapToDto(saved);
    }

    public SeatDto getSeatById(Long id)
    {
        Seat seat= seatRepository.findById(id)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Seat Not Found"));

        return mapToDto(seat);
    }

    public SeatDto getSeatByNumber(String seatNumber)
    {
        Seat seat = seatRepository.findBySeatNumber(seatNumber)
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Seat Not Found"));

        return mapToDto(seat);
    }
    public List<SeatDto> getSeatsByType(String seatType)
    {
        List<Seat> seats=seatRepository.findBySeatType(seatType);
        if(seats.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"No seats Found of Type:"+seatType);
        }
        return seats.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<SeatDto> getAllSeats()
    {
        List<Seat> seats=seatRepository.findAll();
        if(seats.isEmpty())
        {
           throw  new ResponseStatusException(HttpStatus.NOT_FOUND,"Seat Not Found");
        }

        return seats.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public SeatDto mapToDto(Seat seat)
    {
        SeatDto seatDto = new SeatDto();
        seatDto.setId(seat.getId());
        seatDto.setSeatNumber(seat.getSeatNumber());
        seatDto.setSeatType(seat.getSeatType());
        seatDto.setBasePrice(seat.getBasePrice());

        Screen screen = seat.getScreen();
        if (screen != null) {
            ScreenDto screenDto = new ScreenDto(
                    screen.getId(),
                    screen.getName(),
                    screen.getTotalSeats(),
                    null
            );
            seatDto.setScreen(screenDto);
        }

        return seatDto;

    }

    public Seat mapToEntity(SeatDto seatDto)
    {
        Seat seat= new Seat();
        seat.setId(seatDto.getId());
        seat.setSeatNumber(seatDto.getSeatNumber());
        seat.setSeatType(seatDto.getSeatType());
        seat.setBasePrice(seatDto.getBasePrice());
        return seat;
    }
}
