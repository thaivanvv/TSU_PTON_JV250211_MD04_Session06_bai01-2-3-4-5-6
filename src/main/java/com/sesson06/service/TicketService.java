package com.sesson06.service;

import com.sesson06.model.dto.TicketDto;
import com.sesson06.model.entity.Ticket;
import com.sesson06.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TicketService {
    @Autowired
    private TicketRepository ticketRepository;

    @Autowired
    private ShowTimeService showTimeService;

    public List<Ticket> findAll(){
        return ticketRepository.findAll();
    }

    public Ticket findById(Long id){
        return ticketRepository.findById(id).orElse(null);
    }

    public Ticket save(TicketDto ticketDto){
        return ticketRepository.save(convertDtoToEntity(ticketDto));
    }

    public Ticket update(long id,TicketDto ticketDto){
        Ticket ticket = findById(id);

        ticket.setUserName(ticketDto.getUserName());
        ticket.setPhoneNumber(ticketDto.getPhoneNumber());
        ticket.setShowTime(showTimeService.findById(ticketDto.getShowTimeId()));
        ticket.setSeatNumber(ticketDto.getSeatNumber());

        return ticketRepository.save(ticket);
    }

    public void delete(Long id){
        ticketRepository.deleteById(id);
    }

    public Ticket convertDtoToEntity(TicketDto ticketDto){
        return Ticket.builder()
                .userName(ticketDto.getUserName())
                .phoneNumber(ticketDto.getPhoneNumber())
                .showTime(showTimeService.findById(ticketDto.getShowTimeId()))
                .seatNumber(ticketDto.getSeatNumber())
                .build();
    }
}
