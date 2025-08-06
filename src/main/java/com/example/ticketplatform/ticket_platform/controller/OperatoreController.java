package com.example.ticketplatform.ticket_platform.controller;

import com.example.ticketplatform.ticket_platform.model.*;
import com.example.ticketplatform.ticket_platform.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/operatore")
public class OperatoreController {
    
    @Autowired
    private TicketService ticketService;
    
    @Autowired
    private NotaService notaService;
    
    @Autowired
    private OperatoreService operatoreService;
    
    // Dashboard operatore
    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        
        Operatore operatore = operatoreService.findByEmail(email);
        if (operatore == null) {
            return "redirect:/login";
        }
        
        List<Ticket> tickets = ticketService.findByOperatore(operatore.getId());
        
        model.addAttribute("operatore", operatore);
        model.addAttribute("tickets", tickets);
        return "operatore/dashboard";
    }
    
    // Dettaglio ticket
    @GetMapping("/ticket/{id}")
    public String ticketDetail(@PathVariable Long id, Model model) {
        Optional<Ticket> ticket = ticketService.findById(id);
        if (ticket.isEmpty()) {
            return "redirect:/operatore/dashboard";
        }
        
        // Verifica che il ticket sia assegnato all'operatore loggato
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Operatore operatore = operatoreService.findByEmail(email);
        
        if (operatore == null || !ticket.get().getOperatore().getId().equals(operatore.getId())) {
            return "redirect:/operatore/dashboard";
        }
        
        List<Nota> note = notaService.findByTicketId(id);
        
        model.addAttribute("ticket", ticket.get());
        model.addAttribute("note", note);
        model.addAttribute("newNota", new Nota());
        model.addAttribute("operatore", operatore);
        return "operatore/ticket-detail";
    }
    
    // Aggiorna stato ticket
    @PostMapping("/ticket/{id}/stato")
    public String updateStato(@PathVariable Long id, @RequestParam StatoTicket nuovoStato) {
        // Verifica che il ticket sia assegnato all'operatore loggato
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Operatore operatore = operatoreService.findByEmail(email);
        
        if (operatore != null) {
            Optional<Ticket> ticket = ticketService.findById(id);
            if (ticket.isPresent() && ticket.get().getOperatore().getId().equals(operatore.getId())) {
                ticketService.updateStato(id, nuovoStato);
            }
        }
        
        return "redirect:/operatore/ticket/" + id;
    }
    
    // Aggiungi nota
    @PostMapping("/ticket/{id}/nota")
    public String addNota(@PathVariable Long id, 
                         @Valid @ModelAttribute("newNota") Nota nota, 
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            Optional<Ticket> ticket = ticketService.findById(id);
            if (ticket.isEmpty()) {
                return "redirect:/operatore/dashboard";
            }
            
            List<Nota> note = notaService.findByTicketId(id);
            
            model.addAttribute("ticket", ticket.get());
            model.addAttribute("note", note);
            return "operatore/ticket-detail";
        }
        
        // Verifica che il ticket sia assegnato all'operatore loggato
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        Operatore operatore = operatoreService.findByEmail(email);
        
        if (operatore != null) {
            Optional<Ticket> ticket = ticketService.findById(id);
            if (ticket.isPresent() && ticket.get().getOperatore().getId().equals(operatore.getId())) {
                nota.setTicket(ticket.get());
                nota.setAutore(operatore);
                notaService.save(nota);
            }
        }
        
        return "redirect:/operatore/ticket/" + id;
    }
    
    // Profilo operatore
    @GetMapping("/profilo")
    public String profilo(Model model) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        
        Operatore operatore = operatoreService.findByEmail(email);
        if (operatore == null) {
            return "redirect:/login";
        }
        
        model.addAttribute("operatore", operatore);
        return "operatore/profilo";
    }
    
    // Aggiorna stato disponibilità
    @PostMapping("/profilo/stato")
    public String updateStatoDisponibilita(@RequestParam StatoOperatore nuovoStato) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String email = auth.getName();
        
        Operatore operatore = operatoreService.findByEmail(email);
        if (operatore != null) {
            operatore.setStato(nuovoStato);
            operatoreService.save(operatore);
        }
        
        return "redirect:/operatore/profilo";
    }
}
