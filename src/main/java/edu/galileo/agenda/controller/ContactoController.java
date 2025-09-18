package edu.galileo.agenda.controller;

import edu.galileo.agenda.model.Contacto;
import edu.galileo.agenda.service.ContactoService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/contacto")
public class ContactoController {

    private final ContactoService contactoService;

    // Constructor inyectando el servicio
    public ContactoController(ContactoService contactoService) {
        this.contactoService = contactoService;
    }

    // Obtener todos los contactos
    @GetMapping
    public List<Contacto> getAll() {
        return this.contactoService.list();
    }

    // Agregar un contacto
    @PostMapping
    public Contacto add(@RequestBody Contacto contacto) {
        return this.contactoService.add(contacto);
    }
}
