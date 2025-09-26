package com.sesson06.service;

import com.sesson06.model.dto.MovieDto;
import com.sesson06.model.entity.Movie;
import com.sesson06.repository.MovieRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {
    @Autowired
    private MovieRepository movieRepository;

    public List<Movie> findAll(){
        return  movieRepository.findAll();
    }

    public Movie  findById(Long id){
        return movieRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Not Found"));
    }

    public Movie save(MovieDto movie){
        return movieRepository.save(convertDtoToEntity(movie));
    }

    public Movie update(long id,MovieDto movieDto){
        Movie movie = findById(id);

        movie.setTitle(movieDto.getTitle());
        movie.setDescription(movieDto.getDescription());
        movie.setDuration(movieDto.getDuration());

        return movieRepository.save(movie);
    }

    public void delete(long id){
        Movie movie = findById(id);
        movieRepository.delete(movie);
    }

    public Movie convertDtoToEntity(MovieDto movieDto){
        return Movie.builder()
                .title(movieDto.getTitle())
                .description(movieDto.getDescription())
                .duration(movieDto.getDuration())
                .build();
    }
}
