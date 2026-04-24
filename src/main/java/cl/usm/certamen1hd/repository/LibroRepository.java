package cl.usm.certamen1hd.repository;

import cl.usm.certamen1hd.model.Libro;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LibroRepository extends MongoRepository<Libro, String> {


    List<Libro> findByAutor(String autor);
    @Query("{ '$or': [ { 'titulo': { '$regex': ?0, '$options': 'i' } }, { 'autor': { '$regex': ?0, '$options': 'i' } } ] }")
    List<Libro> findByTituloOrAutorRegex(String search);
}