package com.sesson06.controller;

import com.sesson06.model.dto.DataResponse;
import com.sesson06.model.dto.MovieDto;
import com.sesson06.model.entity.Movie;
import com.sesson06.service.MovieService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/movies")
public class MovieController {
    @Autowired
    private MovieService movieService;

    @GetMapping
    public ResponseEntity<?> findAll(){
        List<Movie> movies = movieService.findAll();
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(movies)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody MovieDto movieDto){
        Movie movie = movieService.save(movieDto);
        return  ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(movie)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody MovieDto movieDto, @PathVariable long id){
        Movie movie = movieService.update(id,movieDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(movie)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable long id){
        movieService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
