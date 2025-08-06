-- Script per popolare il database con dati iniziali
-- Questo file viene eseguito automaticamente da Spring Boot

-- Inserimento categorie (già caricate a DB)
INSERT INTO categoria (nome, descrizione) VALUES
('Bug', 'Problemi tecnici e bug del software'),
('Feature Request', 'Richieste di nuove funzionalità'),
('Supporto', 'Richiesta di supporto generale'),
('Documentazione', 'Problemi con la documentazione');

-- Inserimento operatori (già caricati a DB)
-- Password: operatore123 (BCrypt encoded)
INSERT INTO operatore (email, password, nome, cognome, stato) VALUES
('operatore@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Mario', 'Rossi', 'DISPONIBILE'),
('operatore2@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Giulia', 'Bianchi', 'DISPONIBILE'),
('operatore3@example.com', '$2a$10$N.zmdr9k7uOCQb376NoUnuTJ8iAt6Z5EHsM8lE9lBOsl7iKTVEFDa', 'Luca', 'Verdi', 'DISPONIBILE');

-- Admin è gestito tramite Spring Security (già presente a database secondo la consegna)
-- Credenziali: admin@example.com / admin123