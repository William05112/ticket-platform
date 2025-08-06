package com.example.ticketplatform.ticket_platform.controller;

import com.example.ticketplatform.ticket_platform.model.*;
import com.example.ticketplatform.ticket_platform.repository.*;
import com.example.ticketplatform.ticket_platform.service.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/admin")
public class AdminController {
    
    @Autowired
    private TicketService ticketService;
    
    @Autowired
    private NotaService notaService;
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    @Autowired
    private OperatoreRepository operatoreRepository;
    
    // DEBUG: Endpoint temporaneo per verificare i dati
    @GetMapping("/debug")
    @ResponseBody
    public String debug() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DEBUG INFO ===\n");
        
        // Verifica operatori nel database
        List<Operatore> operatori = operatoreRepository.findAll();
        sb.append("Operatori nel database: ").append(operatori.size()).append("\n");
        
        for (Operatore operatore : operatori) {
            sb.append("- ").append(operatore.getEmail())
              .append(" | ").append(operatore.getNome()).append(" ").append(operatore.getCognome())
              .append(" | Password: ").append(operatore.getPassword())
              .append("\n");
        }
        
        // Verifica categorie
        List<Categoria> categorie = categoriaRepository.findAll();
        sb.append("\nCategorie nel database: ").append(categorie.size()).append("\n");
        
        for (Categoria categoria : categorie) {
            sb.append("- ").append(categoria.getNome()).append(": ").append(categoria.getDescrizione()).append("\n");
        }
        
        sb.append("\n=== FINE DEBUG ===\n");
        return sb.toString();
    }
    
    // DEBUG: Test autenticazione
    @GetMapping("/debug-auth")
    @ResponseBody
    public String debugAuth(@RequestParam String email, @RequestParam String password) {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DEBUG AUTH ===\n");
        sb.append("Email: ").append(email).append("\n");
        sb.append("Password: ").append(password).append("\n");
        
        // Verifica se l'utente esiste nel database
        Optional<Operatore> operatore = operatoreRepository.findByEmail(email);
        if (operatore.isPresent()) {
            sb.append("Operatore trovato nel database: ").append(operatore.get().getNome()).append(" ").append(operatore.get().getCognome()).append("\n");
            sb.append("Password nel DB: ").append(operatore.get().getPassword()).append("\n");
        } else {
            sb.append("Operatore NON trovato nel database\n");
        }
        
        // Verifica se è admin
        if ("admin@example.com".equals(email)) {
            sb.append("È un admin\n");
            sb.append("Password admin hardcoded: $2a$10$92IXUNpkjO0rOQ5byMi.Ye4oKoEa3Ro9llC/.og/at2.uheWG/igi\n");
        }
        
        sb.append("=== FINE DEBUG AUTH ===\n");
        return sb.toString();
    }
    
    // DEBUG: Test service e repository
    @GetMapping("/debug-service")
    @ResponseBody
    public String debugService() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== DEBUG SERVICE ===\n");
        
        try {
            // Test TicketService
            List<Ticket> tickets = ticketService.findAll();
            sb.append("TicketService.findAll(): ").append(tickets.size()).append(" ticket trovati\n");
            
            // Test CategoriaRepository
            List<Categoria> categorie = categoriaRepository.findAll();
            sb.append("CategoriaRepository.findAll(): ").append(categorie.size()).append(" categorie trovate\n");
            
            // Test OperatoreRepository
            List<Operatore> operatori = operatoreRepository.findAll();
            sb.append("OperatoreRepository.findAll(): ").append(operatori.size()).append(" operatori trovati\n");
            
            sb.append("=== TUTTI I SERVICE FUNZIONANO ===\n");
        } catch (Exception e) {
            sb.append("ERRORE: ").append(e.getMessage()).append("\n");
            e.printStackTrace();
        }
        
        sb.append("=== FINE DEBUG SERVICE ===\n");
        return sb.toString();
    }
    
    // Dashboard admin
    @GetMapping("/dashboard")
    public String dashboard(@RequestParam(value = "search", required = false) String search, Model model) {
        System.out.println("DEBUG: Accesso alla dashboard admin");
        model.addAttribute("tickets", new ArrayList<>());
        model.addAttribute("search", search);
        System.out.println("DEBUG: Dashboard admin caricata con successo");
        return "admin/dashboard";
    }
    
    // Form creazione ticket
    @GetMapping("/ticket/new")
    public String newTicketForm(Model model) {
        List<Categoria> categorie = categoriaRepository.findAll();
        List<Operatore> operatoriDisponibili = operatoreRepository.findByStato(StatoOperatore.DISPONIBILE);
        
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("categorie", categorie);
        model.addAttribute("operatori", operatoriDisponibili);
        model.addAttribute("stati", StatoTicket.values());
        return "admin/ticket-form";
    }
    
    // Salva nuovo ticket
    @PostMapping("/ticket/new")
    public String saveTicket(@Valid @ModelAttribute("ticket") Ticket ticket, 
                           BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Categoria> categorie = categoriaRepository.findAll();
            List<Operatore> operatoriDisponibili = operatoreRepository.findByStato(StatoOperatore.DISPONIBILE);
            
            model.addAttribute("categorie", categorie);
            model.addAttribute("operatori", operatoriDisponibili);
            model.addAttribute("stati", StatoTicket.values());
            return "admin/ticket-form";
        }
        
        ticketService.save(ticket);
        return "redirect:/admin/dashboard";
    }
    
    // Form modifica ticket
    @GetMapping("/ticket/{id}/edit")
    public String editTicketForm(@PathVariable Long id, Model model) {
        Optional<Ticket> ticket = ticketService.findById(id);
        if (ticket.isEmpty()) {
            return "redirect:/admin/dashboard";
        }
        
        List<Categoria> categorie = categoriaRepository.findAll();
        List<Operatore> operatoriDisponibili = operatoreRepository.findByStato(StatoOperatore.DISPONIBILE);
        
        model.addAttribute("ticket", ticket.get());
        model.addAttribute("categorie", categorie);
        model.addAttribute("operatori", operatoriDisponibili);
        model.addAttribute("stati", StatoTicket.values());
        return "admin/ticket-form";
    }
    
    // Aggiorna ticket
    @PostMapping("/ticket/{id}/edit")
    public String updateTicket(@PathVariable Long id, 
                              @Valid @ModelAttribute("ticket") Ticket ticket, 
                              BindingResult result, Model model) {
        if (result.hasErrors()) {
            List<Categoria> categorie = categoriaRepository.findAll();
            List<Operatore> operatoriDisponibili = operatoreRepository.findByStato(StatoOperatore.DISPONIBILE);
            
            model.addAttribute("categorie", categorie);
            model.addAttribute("operatori", operatoriDisponibili);
            model.addAttribute("stati", StatoTicket.values());
            return "admin/ticket-form";
        }
        
        ticket.setId(id);
        ticketService.save(ticket);
        return "redirect:/admin/dashboard";
    }
    
    // Elimina ticket
    @PostMapping("/ticket/{id}/delete")
    public String deleteTicket(@PathVariable Long id) {
        ticketService.deleteById(id);
        return "redirect:/admin/dashboard";
    }
    
    // Dettaglio ticket
    @GetMapping("/ticket/{id}")
    public String ticketDetail(@PathVariable Long id, Model model) {
        Optional<Ticket> ticket = ticketService.findById(id);
        if (ticket.isEmpty()) {
            return "redirect:/admin/dashboard";
        }
        
        List<Nota> note = notaService.findByTicketId(id);
        
        model.addAttribute("ticket", ticket.get());
        model.addAttribute("note", note);
        model.addAttribute("newNota", new Nota());
        return "admin/ticket-detail";
    }
    
    // Aggiungi nota
    @PostMapping("/ticket/{id}/nota")
    public String addNota(@PathVariable Long id, 
                         @Valid @ModelAttribute("newNota") Nota nota, 
                         BindingResult result, Model model) {
        if (result.hasErrors()) {
            Optional<Ticket> ticket = ticketService.findById(id);
            if (ticket.isEmpty()) {
                return "redirect:/admin/dashboard";
            }
            
            List<Nota> note = notaService.findByTicketId(id);
            
            model.addAttribute("ticket", ticket.get());
            model.addAttribute("note", note);
            return "admin/ticket-detail";
        }
        
        Optional<Ticket> ticket = ticketService.findById(id);
        if (ticket.isPresent()) {
            nota.setTicket(ticket.get());
            notaService.save(nota);
        }
        
        return "redirect:/admin/ticket/" + id;
    }
    

}
