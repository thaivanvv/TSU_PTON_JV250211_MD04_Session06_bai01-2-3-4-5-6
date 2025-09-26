package com.sesson06.service;

import com.sesson06.model.dto.ShowTimeDto;
import com.sesson06.model.entity.ShowTime;
import com.sesson06.repository.ShowTimeRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShowTimeService {
    @Autowired
    private ShowTimeRepository showTimeRepository;

    @Autowired
    private MovieService movieService;

    @Autowired
    private ScreenRoomService screenRoomService;

    public List<ShowTime> findAll(){
        return showTimeRepository.findAll();
    }

    public ShowTime save(ShowTimeDto showTimeDto) {
        List<ShowTime> showTimes = findAll();
        boolean isDuplicate = showTimes.stream().anyMatch(
                s -> s.getShowTime().equals(showTimeDto.getShowTime())
        );

        if(isDuplicate){
            return null;
        } else {
            return showTimeRepository.save(convertDtoToEntity(showTimeDto));
        }
    }

    public ShowTime update(long id, ShowTimeDto showTimeDto){
        List<ShowTime> showTimes = findAll();
        ShowTime showTimeOld = findById(id);
        boolean isDuplicate = showTimes.stream().anyMatch(
                s -> s.getShowTime().equals(showTimeDto.getShowTime())
                        && s.getId() != id);

        if(isDuplicate){
            return null;
        } else {
            showTimeOld.setMovie(movieService.findById(showTimeDto.getScreenRoomId()));
            showTimeOld.setScreenRoom(screenRoomService.findById(showTimeDto.getScreenRoomId()));
            showTimeOld.setShowTime(showTimeDto.getShowTime());

            return showTimeRepository.save(showTimeOld);
        }
    }

    public void delete(long id){
        ShowTime showTime = findById(id);
        showTimeRepository.delete(showTime);
    }
    public ShowTime findById(Long id){
        return showTimeRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Entity not found"));
    }

    public ShowTime convertDtoToEntity(ShowTimeDto showTimeDto){
        return ShowTime.builder()
                .movie(movieService.findById(showTimeDto.getMovieId()))
                .screenRoom(screenRoomService.findById(showTimeDto.getScreenRoomId()))
                .showTime(showTimeDto.getShowTime())
                .build();
    }
}
