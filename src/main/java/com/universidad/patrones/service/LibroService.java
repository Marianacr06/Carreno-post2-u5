package com.universidad.patrones.service;

import com.universidad.patrones.dto.*;
import com.universidad.patrones.mapper.LibroMapper;
import com.universidad.patrones.model.Libro;
import com.universidad.patrones.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final LibroMapper mapper;

    public LibroService(LibroRepository libroRepository, LibroMapper mapper) {
        this.libroRepository = libroRepository;
        this.mapper = mapper;
    }

    //  Listar todos
    public List<LibroResponseDTO> findAll() {
        return libroRepository.findAll()
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }

    //  Buscar por ID
    public LibroResponseDTO findById(Long id) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado con id " + id));

        return mapper.toResponse(libro);
    }

    //  Guardar
    public LibroResponseDTO save(LibroRequestDTO dto) {
        Libro libro = mapper.toEntity(dto);
        Libro guardado = libroRepository.save(libro);
        return mapper.toResponse(guardado);
    }

    //  Actualizar
    public LibroResponseDTO update(Long id, LibroRequestDTO dto) {
        Libro libro = libroRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Libro no encontrado"));

        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro.setAnioPublicacion(dto.getAnioPublicacion());
        libro.setCategoria(dto.getCategoria());

        Libro actualizado = libroRepository.save(libro);
        return mapper.toResponse(actualizado);
    }

    // Eliminar
    public void deleteById(Long id) {
        if (!libroRepository.existsById(id)) {
            throw new RuntimeException("Libro no encontrado");
        }
        libroRepository.deleteById(id);
    }

    //  Buscar por título
    public List<LibroResponseDTO> buscarPorTitulo(String titulo) {
        return libroRepository.findByTituloContainingIgnoreCase(titulo)
                .stream()
                .map(mapper::toResponse)
                .collect(Collectors.toList());
    }
}