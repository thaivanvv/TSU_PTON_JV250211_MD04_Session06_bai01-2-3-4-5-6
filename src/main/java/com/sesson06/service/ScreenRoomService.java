package com.sesson06.service;

import com.sesson06.model.dto.ScreenRoomDto;
import com.sesson06.model.entity.ScreenRoom;
import com.sesson06.repository.ScreenRoomRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScreenRoomService {
    @Autowired
    private ScreenRoomRepository screenRoomRepository;

    @Autowired
    private CinemaService cinemaService;

    public List<ScreenRoom> findAll(){
        return screenRoomRepository.findAll();
    }

    public ScreenRoom save(ScreenRoomDto screenRoomDto){
        return screenRoomRepository.save(convertDtoToEntity(screenRoomDto));
    }

    public ScreenRoom update(long id,ScreenRoomDto screenRoomDto){
        ScreenRoom screenRoom = findById(id);

        screenRoom.setName(screenRoomDto.getName());
        screenRoom.setCapacity(screenRoomDto.getCapacity());
        screenRoom.setType(screenRoomDto.getType());
        screenRoom.setCinema(cinemaService.findById(screenRoomDto.getCinemaId()));

        return screenRoomRepository.save(screenRoom);
    }

    public void delete(long id){
        ScreenRoom screenRoom = findById(id);
        screenRoomRepository.delete(screenRoom);
    }

    public ScreenRoom findById(Long id){
        return screenRoomRepository.findById(id).orElseThrow(()->new EntityNotFoundException("Not Found"));
    }

    public ScreenRoom convertDtoToEntity(ScreenRoomDto screenRoomDto){
        return ScreenRoom.builder()
                .name(screenRoomDto.getName())
                .capacity(screenRoomDto.getCapacity())
                .type(screenRoomDto.getType())
                .cinema(cinemaService.findById(screenRoomDto.getCinemaId()))
                .build();
    }
}
