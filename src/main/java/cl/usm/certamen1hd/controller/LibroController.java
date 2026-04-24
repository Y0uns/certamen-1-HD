package cl.usm.certamen1hd.controller;


import cl.usm.certamen1hd.model.Libro;
import cl.usm.certamen1hd.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping("/libros")
    public ResponseEntity<?> getLibros(@RequestParam(required = false) String search) {
        try {
            List<Libro> libros = libroService.getLibros(search);

            if (libros.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontraron libros");
            }

            return ResponseEntity.ok(libros);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al obtener los libros");
        }
    }

    @PostMapping("/crearLibro")
    public ResponseEntity<?> crearLibro(@Valid @RequestBody Libro libro) {
        try {
            Libro nuevoLibro = libroService.crearLibro(libro);
            return ResponseEntity.status(HttpStatus.CREATED).body(nuevoLibro);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al crear el libro");
        }
    }

    @GetMapping("/libros/{autor}")
    public ResponseEntity<?> getLibrosPorAutor(@PathVariable String autor) {
        try {
            List<Libro> libros = libroService.getLibrosPorAutor(autor);

            if (libros.isEmpty()) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body("No se encontraron libros para el autor: " + autor);
            }

            return ResponseEntity.ok(libros);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error al buscar libros por autor");
        }
    }
}
