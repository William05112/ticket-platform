package com.example.ticketplatform.ticket_platform.repository;

import com.example.ticketplatform.ticket_platform.model.Operatore;
import com.example.ticketplatform.ticket_platform.model.StatoOperatore;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface OperatoreRepository extends JpaRepository<Operatore, Long> {
    Optional<Operatore> findByEmail(String email);
    List<Operatore> findByStato(StatoOperatore stato);
    List<Operatore> findByStatoNot(StatoOperatore stato);
}
