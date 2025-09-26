package com.sesson06.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ScreenRoomDto {
    private String name;
    private int capacity;
    private String type;
    private long cinemaId;
}
