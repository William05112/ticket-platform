package com.example.ticketplatform.ticket_platform.repository;

import com.example.ticketplatform.ticket_platform.model.Nota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NotaRepository extends JpaRepository<Nota, Long> {
    List<Nota> findByTicketIdOrderByDataCreazioneDesc(Long ticketId);
    List<Nota> findByAutoreIdOrderByDataCreazioneDesc(Long autoreId);
}
