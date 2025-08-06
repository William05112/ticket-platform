package com.example.ticketplatform.ticket_platform.service;

import com.example.ticketplatform.ticket_platform.model.StatoTicket;
import com.example.ticketplatform.ticket_platform.model.Ticket;
import com.example.ticketplatform.ticket_platform.repository.TicketRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TicketService {
    
    @Autowired
    private TicketRepository ticketRepository;
    
    public List<Ticket> findAll() {
        return ticketRepository.findAll();
    }
    
    public Optional<Ticket> findById(Long id) {
        return ticketRepository.findById(id);
    }
    
    public Ticket save(Ticket ticket) {
        return ticketRepository.save(ticket);
    }
    
    public void deleteById(Long id) {
        ticketRepository.deleteById(id);
    }
    
    public List<Ticket> findByTitolo(String titolo) {
        return ticketRepository.findByTitoloContainingIgnoreCase(titolo);
    }
    
    public List<Ticket> findByCategoria(Long categoriaId) {
        return ticketRepository.findByCategoriaId(categoriaId);
    }
    
    public List<Ticket> findByStato(StatoTicket stato) {
        return ticketRepository.findByStato(stato);
    }
    
    public List<Ticket> findByOperatore(Long operatoreId) {
        return ticketRepository.findByOperatoreId(operatoreId);
    }
    
    public Ticket updateStato(Long ticketId, StatoTicket nuovoStato) {
        Optional<Ticket> ticketOpt = ticketRepository.findById(ticketId);
        if (ticketOpt.isPresent()) {
            Ticket ticket = ticketOpt.get();
            ticket.setStato(nuovoStato);
            return ticketRepository.save(ticket);
        }
        return null;
    }
    
    public List<Ticket> findByFiltri(String titolo, Long categoriaId, StatoTicket stato) {
        return ticketRepository.findByFiltri(titolo, categoriaId, stato);
    }
}
