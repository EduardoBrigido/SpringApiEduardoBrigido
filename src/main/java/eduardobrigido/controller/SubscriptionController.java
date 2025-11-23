package eduardobrigido.controller;

import eduardobrigido.models.Subscription;
import eduardobrigido.repository.SubscriptionRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

    @RestController
    @RequestMapping("/subscriptions")
    @Slf4j

    public class SubscriptionController {

        private final SubscriptionRepository repository;

        public SubscriptionController(SubscriptionRepository repository) {
            this.repository = repository;
        }

        @GetMapping
        public List<Subscription> listSubscriptions() {
            log.info("Mostrando todas as assinaturas");
            return repository.findAll();
        }

        @GetMapping("/{id}")
        public ResponseEntity<Subscription> viewSubscription(@PathVariable int id) {
            return repository.findById(id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        }

        @PostMapping
        public Subscription createSubscription(@RequestBody Subscription novaSubscription) {
            log.info("Criando uma nova assinatura: {} - {}", novaSubscription.getTipo(), novaSubscription.getNome());
            return repository.save(novaSubscription);
        }

        @PutMapping("/{id}")
        public ResponseEntity<Subscription> updateSubscription(@PathVariable int id, @RequestBody Subscription novaSubscription) {
            return repository.findById(id)
                    .map(sub -> {
                        sub.setNome(novaSubscription.getNome());
                        sub.setValor(novaSubscription.getValor());
                        sub.setTipo(novaSubscription.getTipo());
                        return ResponseEntity.ok(repository.save(sub));
                    })
                    .orElse(ResponseEntity.notFound().build());
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<String> deleteSubscription(@PathVariable int id) {
            if (!repository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }
            repository.deleteById(id);
            return ResponseEntity.ok("Assinatura deletada");
        }
    }


