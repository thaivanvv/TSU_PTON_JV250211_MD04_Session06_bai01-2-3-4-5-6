package com.sesson06.controller;

import com.sesson06.model.dto.CinemaDto;
import com.sesson06.model.dto.DataResponse;
import com.sesson06.model.entity.Cinema;
import com.sesson06.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cinemas")
public class CinemaController {
    @Autowired
    private CinemaService cinemaService;

    @GetMapping
    public ResponseEntity<?> getAll(){
        List<Cinema> cinemas = cinemaService.findAll();
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(cinemas)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable long id){
        Cinema cinema = cinemaService.findById(id);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(cinema)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody CinemaDto cinemaDto){
        Cinema cinema = cinemaService.save(cinemaDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(cinema)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody CinemaDto cinemaDto, @PathVariable long id){
        Cinema cinema = cinemaService.update(id,cinemaDto);

        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(cinema)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        cinemaService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
