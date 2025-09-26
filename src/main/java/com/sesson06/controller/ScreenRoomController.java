package com.sesson06.controller;

import com.sesson06.model.dto.DataResponse;
import com.sesson06.model.dto.ScreenRoomDto;
import com.sesson06.model.entity.ScreenRoom;
import com.sesson06.service.ScreenRoomService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/screenrooms")
public class ScreenRoomController {
    @Autowired
    private ScreenRoomService screenRoomService;

    @GetMapping
    public ResponseEntity<?> findAll(){
        List<ScreenRoom> screenRooms = screenRoomService.findAll();
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(screenRooms)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
        ScreenRoom screenRoom = screenRoomService.findById(id);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(screenRoom)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody ScreenRoomDto screenRoomDto){
        ScreenRoom screenRoom = screenRoomService.save(screenRoomDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(screenRoom)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody ScreenRoomDto screenRoomDto, @PathVariable Long id){
        ScreenRoom screenRoom = screenRoomService.update(id, screenRoomDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(screenRoom)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        screenRoomService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
