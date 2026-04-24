package cl.usm.certamen1hd.service;

import cl.usm.certamen1hd.model.Libro;
import cl.usm.certamen1hd.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros(String search) {
        if (search != null && !search.isBlank()) {
            return libroRepository.findByTituloOrAutorRegex(search);
        }
        return libroRepository.findAll();
    }

    public Libro crearLibro(Libro libro) {
        return libroRepository.save(libro);
    }

    public List<Libro> getLibrosPorAutor(String autor) {
        return libroRepository.findByAutor(autor);
    }
}