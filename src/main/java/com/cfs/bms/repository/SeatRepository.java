package com.cfs.bms.repository;

import com.cfs.bms.model.Booking;
import com.cfs.bms.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long>
{


    Optional<Seat> findBySeatNumber(String SeatNumber);

    List<Seat> findBySeatType(String SeatType);

}
