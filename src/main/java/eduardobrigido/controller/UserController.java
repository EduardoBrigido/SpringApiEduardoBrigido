package eduardobrigido.controller;

import eduardobrigido.models.User;
import eduardobrigido.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@Slf4j

public class UserController {

    private final UserRepository repository;

    public UserController(UserRepository repository) {
        this.repository = repository;
    }

    @GetMapping
    public List<User> listUsers() {
        log.info("Listando todos os usuários");
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> viewUser(@PathVariable int id) {
        log.info("Consultando usuário com id {}", id);
        return repository.findById(id)
                .map(user -> {
                    log.info("Usuário encontrado: {}", user.getNome());
                    return ResponseEntity.ok(user);
                })
                .orElseGet(() -> {
                    log.warn("Usuário com id {} não encontrado", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @PostMapping
    public User createUser(@RequestBody User novoUser) {
        log.info("Criando novo usuário: {}", novoUser.getNome());
        return repository.save(novoUser);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable int id, @RequestBody User novoUser) {
        log.info("Atualizando usuário com id {}", id);
        return repository.findById(id)
                .map(user -> {
                    user.setNome(novoUser.getNome());
                    log.info("Usuário atualizado: {}", user.getNome());
                    return ResponseEntity.ok(repository.save(user));
                })
                .orElseGet(() -> {
                    log.warn("Usuário com id {} não encontrado para atualização", id);
                    return ResponseEntity.notFound().build();
                });
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUser(@PathVariable int id) {
        log.info("Tentando deletar usuário com id {}", id);
        if (!repository.existsById(id)) {
            log.warn("Usuário com id {} não encontrado para deleção", id);
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        log.info("Usuário com id {} deletado", id);
        return ResponseEntity.ok("Usuário deletado");
    }
}