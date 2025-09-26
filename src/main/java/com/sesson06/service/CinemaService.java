package com.sesson06.service;

import com.sesson06.model.dto.CinemaDto;
import com.sesson06.model.entity.Cinema;
import com.sesson06.repository.CinemaRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CinemaService {
    @Autowired
    private CinemaRepository cinemaRepository;

    public List<Cinema> findAll() {
        return cinemaRepository.findAll();
    }

    public Cinema findById(Long id) {
        return cinemaRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Cinema not found with id: " + id));
    }

    public Cinema convertDtoToEntity(CinemaDto cinemaDto) {
        return Cinema.builder()
                .name(cinemaDto.getName())
                .location(cinemaDto.getLocation())
                .capacity(cinemaDto.getCapacity())
                .build();
    }

    public Cinema save(CinemaDto cinemaDto) {
        return cinemaRepository.save(convertDtoToEntity(cinemaDto));
    }

    public Cinema update(long id,CinemaDto cinemaDto) {
        Cinema cinema = findById(id);

        cinema.setName(cinemaDto.getName());
        cinema.setLocation(cinemaDto.getLocation());
        cinema.setCapacity(cinemaDto.getCapacity());

        return  cinemaRepository.save(cinema);
    }

    public void delete(long id){
        Cinema cinema = findById(id);
        cinemaRepository.delete(cinema);
    }
}
