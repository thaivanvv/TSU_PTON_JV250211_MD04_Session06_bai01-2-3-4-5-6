package com.sesson06.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class TicketDto {
    private String userName;
    private String phoneNumber;
    private long showTimeId;
    private String seatNumber;
}
