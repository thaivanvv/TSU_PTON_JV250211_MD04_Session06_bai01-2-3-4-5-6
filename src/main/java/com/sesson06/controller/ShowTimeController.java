package com.sesson06.controller;

import com.sesson06.model.dto.DataResponse;
import com.sesson06.model.dto.ScreenRoomDto;
import com.sesson06.model.dto.ShowTimeDto;
import com.sesson06.model.entity.ScreenRoom;
import com.sesson06.model.entity.ShowTime;
import com.sesson06.service.ShowTimeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/showtimes")
public class ShowTimeController {
    @Autowired
    private ShowTimeService service;

    @GetMapping
    public ResponseEntity<?> findAll(){
        List<ShowTime> showTimes = service.findAll();
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(showTimes)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
        ShowTime showTime = service.findById(id);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(showTime)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody ShowTimeDto showTimeDto){
        ShowTime showTime = service.save(showTimeDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(showTime)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody ShowTimeDto showTimeDto, @PathVariable Long id){
        ShowTime showTime = service.update(id, showTimeDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(showTime)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
