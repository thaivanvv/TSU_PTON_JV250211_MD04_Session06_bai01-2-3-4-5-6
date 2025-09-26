package com.sesson06.controller;

import com.sesson06.model.dto.DataResponse;
import com.sesson06.model.dto.ShowTimeDto;
import com.sesson06.model.dto.TicketDto;
import com.sesson06.model.entity.ShowTime;
import com.sesson06.model.entity.Ticket;
import com.sesson06.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/tickets")
public class TicketController {
    @Autowired
    private TicketService ticketService;

    @GetMapping
    public ResponseEntity<?> findAll(){
        List<Ticket> tickets = ticketService.findAll();
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(tickets)
                        .build()
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable Long id){
        Ticket ticket = ticketService.findById(id);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(ticket)
                        .build()
        );
    }

    @PostMapping
    public ResponseEntity<?> save(@RequestBody TicketDto ticketDto){
        Ticket ticket = ticketService.save(ticketDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.CREATED)
                        .code(201)
                        .data(ticket)
                        .build()
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody TicketDto ticketDto, @PathVariable Long id){
        Ticket ticket = ticketService.update(id, ticketDto);
        return ResponseEntity.ok().body(
                DataResponse.builder()
                        .status(HttpStatus.OK)
                        .code(200)
                        .data(ticket)
                        .build()
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        ticketService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
