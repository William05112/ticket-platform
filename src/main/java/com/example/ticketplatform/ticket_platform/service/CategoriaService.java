package com.example.ticketplatform.ticket_platform.service;

import com.example.ticketplatform.ticket_platform.model.Categoria;
import com.example.ticketplatform.ticket_platform.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {
    
    @Autowired
    private CategoriaRepository categoriaRepository;
    
    public List<Categoria> findAll() {
        return categoriaRepository.findAll();
    }
    
    public Categoria findById(Long id) {
        return categoriaRepository.findById(id).orElse(null);
    }
    
    public Categoria save(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }
    
    public void deleteById(Long id) {
        categoriaRepository.deleteById(id);
    }
    
    public Categoria findByNome(String nome) {
        return categoriaRepository.findByNome(nome);
    }
}
