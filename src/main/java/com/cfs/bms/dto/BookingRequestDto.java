package com.cfs.bms.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequestDto {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Show ID is required")
    protected Long showId;

    @NotNull(message = "At least one seat must be selected")
    private List<Long> seatIds;

    @NotNull(message = "Payment method is required")
    private String paymentMethod;
}
