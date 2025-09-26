package com.sesson06.model.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ShowTimeDto {
    private long movieId;
    private long screenRoomId;
    @JsonFormat(pattern = "HH:mm dd-MM-yyyy")
    private LocalDateTime showTime;
}
