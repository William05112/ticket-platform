package com.example.ticketplatform.ticket_platform.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "ticket")
public class Ticket {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Il titolo è obbligatorio")
    @Column(nullable = false)
    private String titolo;
    
    @NotBlank(message = "La descrizione è obbligatoria")
    @Column(nullable = false, columnDefinition = "TEXT")
    private String descrizione;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoTicket stato = StatoTicket.DA_FARE;
    
    @Column(nullable = false)
    private LocalDateTime dataCreazione = LocalDateTime.now();
    
    @ManyToOne
    @JoinColumn(name = "categoria_id", nullable = false)
    @NotNull(message = "La categoria è obbligatoria")
    private Categoria categoria;
    
    @ManyToOne
    @JoinColumn(name = "operatore_id", nullable = false)
    @NotNull(message = "L'operatore è obbligatorio")
    private Operatore operatore;
    
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    private List<Nota> note;
    
    // Costruttori
    public Ticket() {}
    
    public Ticket(String titolo, String descrizione, Categoria categoria, Operatore operatore) {
        this.titolo = titolo;
        this.descrizione = descrizione;
        this.categoria = categoria;
        this.operatore = operatore;
        this.stato = StatoTicket.DA_FARE;
        this.dataCreazione = LocalDateTime.now();
    }
    
    // Getter e Setter
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitolo() {
        return titolo;
    }
    
    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }
    
    public String getDescrizione() {
        return descrizione;
    }
    
    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }
    
    public StatoTicket getStato() {
        return stato;
    }
    
    public void setStato(StatoTicket stato) {
        this.stato = stato;
    }
    
    public LocalDateTime getDataCreazione() {
        return dataCreazione;
    }
    
    public void setDataCreazione(LocalDateTime dataCreazione) {
        this.dataCreazione = dataCreazione;
    }
    
    public Categoria getCategoria() {
        return categoria;
    }
    
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
    
    public Operatore getOperatore() {
        return operatore;
    }
    
    public void setOperatore(Operatore operatore) {
        this.operatore = operatore;
    }
    
    public List<Nota> getNote() {
        return note;
    }
    
    public void setNote(List<Nota> note) {
        this.note = note;
    }
}
