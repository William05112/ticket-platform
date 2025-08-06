package com.example.ticketplatform.ticket_platform.repository;

import com.example.ticketplatform.ticket_platform.model.StatoTicket;
import com.example.ticketplatform.ticket_platform.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByTitoloContainingIgnoreCase(String titolo);
    List<Ticket> findByCategoriaId(Long categoriaId);
    List<Ticket> findByStato(StatoTicket stato);
    List<Ticket> findByOperatoreId(Long operatoreId);
    
    @Query("SELECT t FROM Ticket t WHERE " +
           "(:titolo IS NULL OR LOWER(t.titolo) LIKE LOWER(CONCAT('%', :titolo, '%'))) AND " +
           "(:categoriaId IS NULL OR t.categoria.id = :categoriaId) AND " +
           "(:stato IS NULL OR t.stato = :stato)")
    List<Ticket> findByFiltri(@Param("titolo") String titolo,
                              @Param("categoriaId") Long categoriaId,
                              @Param("stato") StatoTicket stato);
}
