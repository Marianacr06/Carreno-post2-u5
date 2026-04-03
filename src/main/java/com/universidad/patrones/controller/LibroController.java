package com.universidad.patrones.controller;

import com.universidad.patrones.dto.*;
import com.universidad.patrones.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Swagger
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/v2/libros")
@Tag(name = "Libros", description = "Operaciones CRUD sobre el catálogo de libros")
public class LibroController {

    private final LibroService service;

    public LibroController(LibroService service) {
        this.service = service;
    }

    //  GET todos
    @Operation(summary = "Listar todos los libros")
    @GetMapping
    public List<LibroResponseDTO> listar() {
        return service.findAll();
    }

    //  GET por id
    @Operation(summary = "Obtener libro por ID")
    @GetMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> obtener(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(service.findById(id));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //  POST crear
    @Operation(summary = "Crear un nuevo libro")
    @PostMapping
    public ResponseEntity<LibroResponseDTO> crear(@Valid @RequestBody LibroRequestDTO dto) {
        LibroResponseDTO libro = service.save(dto);
        return ResponseEntity.status(201).body(libro);
    }

    //  PUT actualizar
    @Operation(summary = "Actualizar un libro existente")
    @PutMapping("/{id}")
    public ResponseEntity<LibroResponseDTO> actualizar(@PathVariable Long id,
                                                       @Valid @RequestBody LibroRequestDTO dto) {
        try {
            return ResponseEntity.ok(service.update(id, dto));
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //  DELETE
    @Operation(summary = "Eliminar un libro por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        try {
            service.deleteById(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    //  Buscar por título
    @Operation(summary = "Buscar libros por título")
    @GetMapping("/buscar")
    public List<LibroResponseDTO> buscar(@RequestParam String titulo) {
        return service.buscarPorTitulo(titulo);
    }
}