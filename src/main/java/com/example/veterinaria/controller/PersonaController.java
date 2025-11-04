package com.example.veterinaria.controller;

import com.example.veterinaria.model.Mascota;
import com.example.veterinaria.model.Persona;
import com.example.veterinaria.service.PersonaService;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/personas")
public class PersonaController {

    private final PersonaService personaService;

    public PersonaController(PersonaService personaService) {
        this.personaService = personaService;
    }

    @GetMapping
    public List<Persona> getAllPersonas() {
        return personaService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mascota>
    obtenerPersonaPorId(@PathVariable Integer id) {
        return personaService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?>
    createPersona(@RequestBody Persona persona) {
        if (persona.getNombre() == null || persona.getNombre().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo nombre es obligatorio");
        }
        if (persona.getApellido() == null || persona.getApellido().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo apellidos es obligatorio");
        }
        if (persona.getDni() == null) {
            return ResponseEntity.badRequest().body("El campo Dni es obligatorio");
        }
        if (persona.getEmail() == null || persona.getEmail().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo email es obligatorio");
        }
        if (persona.getTelefono() == null || persona.getTelefono().trim().isEmpty()) {
            return ResponseEntity.badRequest().body("El campo telefono es obligatorio");
        }

        return ResponseEntity.ok(personaService.createpersona(persona));

    }
}