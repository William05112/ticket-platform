package com.example.ticketplatform.ticket_platform.service;

import com.example.ticketplatform.ticket_platform.model.Nota;
import com.example.ticketplatform.ticket_platform.repository.NotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {
    
    @Autowired
    private NotaRepository notaRepository;
    
    public List<Nota> findAll() {
        return notaRepository.findAll();
    }
    
    public Nota findById(Long id) {
        return notaRepository.findById(id).orElse(null);
    }
    
    public Nota save(Nota nota) {
        return notaRepository.save(nota);
    }
    
    public void deleteById(Long id) {
        notaRepository.deleteById(id);
    }
    
    public List<Nota> findByTicketId(Long ticketId) {
        return notaRepository.findByTicketIdOrderByDataCreazioneDesc(ticketId);
    }
    
    public List<Nota> findByAutoreId(Long autoreId) {
        return notaRepository.findByAutoreIdOrderByDataCreazioneDesc(autoreId);
    }
}
