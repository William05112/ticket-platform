package com.example.ticketplatform.ticket_platform.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Entity
@Table(name = "nota")
public class Nota {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Il testo della nota è obbligatorio")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String testo;
    
    @Column(nullable = false)
    private LocalDateTime dataCreazione = LocalDateTime.now();
    
    @ManyToOne
    @JoinColumn(name = "ticket_id", nullable = false)
    @NotNull(message = "Il ticket è obbligatorio")
    private Ticket ticket;
    
    @ManyToOne
    @JoinColumn(name = "autore_id", nullable = false)
    @NotNull(message = "L'autore è obbligatorio")
    private Operatore autore;
    
    // Costruttori
    public Nota() {}
    
    public Nota(String testo, Ticket ticket, Operatore autore) {
        this.testo = testo;
        this.ticket = ticket;
        this.autore = autore;
        this.dataCreazione = LocalDateTime.now();
    }
    
    // Getter e Setter
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTesto() {
        return testo;
    }
    
    public void setTesto(String testo) {
        this.testo = testo;
    }
    
    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }
    
    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }
    
    public Ticket getTicket() {
        return ticket;
    }
    
    public void setTicket(Ticket ticket) {
        this.ticket = ticket;
    }
    
    public Operatore getAutore() {
        return autore;
    }
    
    public void setAutore(Operatore autore) {
        this.autore = autore;
    }
}