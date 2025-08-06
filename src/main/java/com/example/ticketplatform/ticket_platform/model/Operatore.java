package com.example.ticketplatform.ticket_platform.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "operatore")
public class Operatore {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(nullable = false)
    private String nome;
    
    private String cognome;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatoOperatore stato = StatoOperatore.DISPONIBILE;
    
    @OneToMany(mappedBy = "operatore")
    private List<Ticket> tickets;
    
    // Costruttori
    public Operatore() {}
    
    public Operatore(String email, String password, String nome, String cognome) {
        this.email = email;
        this.password = password;
        this.nome = nome;
        this.cognome = cognome;
        this.stato = StatoOperatore.DISPONIBILE;
    }
    
    // Getter e Setter
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getEmail() {
        return email;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public String getCognome() {
        return cognome;
    }
    
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }
    
    public StatoOperatore getStato() {
        return stato;
    }
    
    public void setStato(StatoOperatore stato) {
        this.stato = stato;
    }
    
    public List<Ticket> getTickets() {
        return tickets;
    }
    
    public void setTickets(List<Ticket> tickets) {
        this.tickets = tickets;
    }
}
