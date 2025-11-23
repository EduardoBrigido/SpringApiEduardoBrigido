package eduardobrigido.controller;

import eduardobrigido.models.Movie;
import eduardobrigido.repository.MovieRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
    @RequestMapping("/movies")
    @Slf4j

    public class MovieController {

        private final MovieRepository repository;

        public MovieController(MovieRepository repository) {
            this.repository = repository;
        }

        @GetMapping
        public List<Movie> listMovies() {
            log.info("Listando todos os filmes");

            return repository.findAll();
        }


        @GetMapping("/{id}")
        public ResponseEntity<Movie> viewMovie(@PathVariable int id) {
            log.info("Consultando filme com id {}", id);
            return repository.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping
        public Movie createMovie(@RequestBody Movie novoMovie) {
            log.info("Criando novo filme: {}", novoMovie.getTitulo());

            return repository.save(novoMovie);
        }

        @PutMapping("/{id}")
        public ResponseEntity<Movie> updateMovie(@PathVariable int id, @RequestBody Movie novoMovie) {
            return repository.findById(id)
                    .map(movie -> {
                        movie.setTitulo(novoMovie.getTitulo());
                        movie.setDescricao(novoMovie.getDescricao());
                        return ResponseEntity.ok(repository.save(movie));
                    })
                    .orElse(ResponseEntity.notFound().build());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteMovie(@PathVariable int id) {
            if (!repository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            repository.deleteById(id);
            return ResponseEntity.ok("Filme deletado");
        }
    }
