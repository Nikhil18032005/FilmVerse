package com.cfs.bms.service;

import com.cfs.bms.dto.SeatDto;
import com.cfs.bms.dto.ShowSeatDto;
import com.cfs.bms.model.Seat;
import com.cfs.bms.model.Show;
import com.cfs.bms.model.ShowSeat;
import com.cfs.bms.repository.SeatRepository;
import com.cfs.bms.repository.ShowRepository;
import com.cfs.bms.repository.ShowSeatRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ShowSeatService {

    private final ShowSeatRepository showSeatRepository;

    private final ShowRepository showRepository;

    private final SeatRepository seatRepository;

    public ShowSeatService(ShowSeatRepository showSeatRepository, ShowRepository showRepository , SeatRepository seatRepository)
    {
        this.showSeatRepository=showSeatRepository;
        this.showRepository= showRepository;
        this.seatRepository= seatRepository;
    }

    public ShowSeatDto createShowSeat(ShowSeatDto showSeatDto)
    {
        Show show = showRepository.findById(showSeatDto.getSeat().getId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Show Not Found"));
        Seat seat = seatRepository.findById(showSeatDto.getSeat().getId())
                .orElseThrow(()->new ResponseStatusException(HttpStatus.NOT_FOUND,"Seat Not Found"));

        ShowSeat showSeat=new ShowSeat();
        showSeat.setShow(show);
        showSeat.setSeat(seat);
        showSeat.setStatus(showSeatDto.getStatus());

        Double price = (showSeatDto.getPrice()!= null)?showSeatDto.getPrice():seat.getBasePrice();
        showSeat.setPrice(price);

        ShowSeat saved = showSeatRepository.save(showSeat);
        return mapToDto(saved);

    }

    public List<ShowSeatDto> getByShowId(Long showId)
    {
        List<ShowSeat> showSeats = showSeatRepository.findByShowId(showId);

        if(showSeats.isEmpty())
        {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Seat Not Found");

        }
        return showSeats.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    public List<ShowSeatDto> getByShowIdAndStatus(Long showId , String status)
    {
        List<ShowSeat> showSeats = showSeatRepository.findByShowIdAndStatus(showId , status);
        if(showSeats.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND , "Seats Not Found");
        }

        return showSeats.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private ShowSeatDto mapToDto(ShowSeat showSeat)
    {
        ShowSeatDto showSeatDto =  new ShowSeatDto();
        showSeatDto.setId(showSeat.getId());
        showSeatDto.setStatus(showSeat.getStatus());
        showSeatDto.setPrice(showSeat.getPrice());

        SeatDto seatDto = new SeatDto();
        seatDto.setId(showSeat.getSeat().getId());
        seatDto.setSeatNumber(showSeat.getSeat().getSeatNumber());
        seatDto.setSeatType(showSeat.getSeat().getSeatType());
        seatDto.setBasePrice(showSeat.getSeat().getBasePrice());
        showSeatDto.setSeat(seatDto);

        return showSeatDto;
    }

    private ShowSeat mapToEntity(ShowSeatDto showSeatDto)
    {
        ShowSeat showSeat=new ShowSeat();
        showSeat.setId(showSeatDto.getId());
        showSeat.setStatus(showSeatDto.getStatus());
        showSeat.setPrice(showSeatDto.getPrice());

        return showSeat;
    }
}
