package com.example.ticketplatform.ticket_platform.controller;

import com.example.ticketplatform.ticket_platform.model.StatoTicket;
import com.example.ticketplatform.ticket_platform.model.Ticket;
import com.example.ticketplatform.ticket_platform.service.TicketService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {
    
    @Autowired
    private TicketService ticketService;
    
    // Visualizzare l'elenco dei ticket con filtri opzionali
    @GetMapping("/tickets")
    public ResponseEntity<List<Ticket>> getTickets(
            @RequestParam(value = "categoria", required = false) Long categoriaId,
            @RequestParam(value = "stato", required = false) String stato) {
        
        List<Ticket> tickets;
        
        if (categoriaId != null && stato != null) {
            // Filtro per categoria e stato
            try {
                StatoTicket statoTicket = StatoTicket.valueOf(stato.toUpperCase());
                tickets = ticketService.findByFiltri(null, categoriaId, statoTicket);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().build();
            }
        } else if (categoriaId != null) {
            // Filtro solo per categoria
            tickets = ticketService.findByCategoria(categoriaId);
        } else if (stato != null) {
            // Filtro solo per stato
            try {
                StatoTicket statoTicket = StatoTicket.valueOf(stato.toUpperCase());
                tickets = ticketService.findByStato(statoTicket);
            } catch (IllegalArgumentException e) {
                return ResponseEntity.badRequest().build();
            }
        } else {
            // Nessun filtro
            tickets = ticketService.findAll();
        }
        
        return ResponseEntity.ok(tickets);
    }
    
    // Dettaglio ticket per ID
    @GetMapping("/tickets/{id}")
    public ResponseEntity<Ticket> getTicketById(@PathVariable Long id) {
        return ticketService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
