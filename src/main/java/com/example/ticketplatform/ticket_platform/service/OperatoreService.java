package com.example.ticketplatform.ticket_platform.service;

import com.example.ticketplatform.ticket_platform.model.Operatore;
import com.example.ticketplatform.ticket_platform.model.StatoOperatore;
import com.example.ticketplatform.ticket_platform.repository.OperatoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OperatoreService {
    
    @Autowired
    private OperatoreRepository operatoreRepository;
    
    public List<Operatore> findAll() {
        return operatoreRepository.findAll();
    }
    
    public Operatore findById(Long id) {
        return operatoreRepository.findById(id).orElse(null);
    }
    
    public Operatore save(Operatore operatore) {
        return operatoreRepository.save(operatore);
    }
    
    public void deleteById(Long id) {
        operatoreRepository.deleteById(id);
    }
    
    public Operatore findByEmail(String email) {
        return operatoreRepository.findByEmail(email).orElse(null);
    }
    
    public List<Operatore> findByStato(StatoOperatore stato) {
        return operatoreRepository.findByStato(stato);
    }
    
    public List<Operatore> findByStatoDisponibile() {
        return operatoreRepository.findByStato(StatoOperatore.DISPONIBILE);
    }
}