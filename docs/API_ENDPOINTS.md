# API Endpoints

## Base URL
```
http://localhost:8080
```

## API Ticket
- `GET /api/tickets` - Lista ticket
- `GET /api/tickets/{id}` - Dettaglio ticket

## Admin
- `GET /admin/dashboard` - Dashboard
- `GET /admin/ticket/new` - Nuovo ticket
- `POST /admin/ticket/new` - Salva ticket
- `GET /admin/ticket/{id}/edit` - Modifica ticket
- `POST /admin/ticket/{id}/edit` - Aggiorna ticket
- `POST /admin/ticket/{id}/delete` - Elimina ticket
- `GET /admin/ticket/{id}` - Dettaglio ticket
- `POST /admin/ticket/{id}/nota` - Aggiungi nota

## Operatore
- `GET /operatore/dashboard` - Dashboard
- `GET /operatore/profilo` - Profilo
- `GET /operatore/ticket/{id}` - Dettaglio ticket

## Stati
- **Ticket**: DA_FARE, IN_CORSO, COMPLETATO, ANNULLATO
- **Operatore**: DISPONIBILE, OCCUPATO, OFFLINE
