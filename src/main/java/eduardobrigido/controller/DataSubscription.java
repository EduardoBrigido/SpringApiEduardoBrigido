package eduardobrigido.controller;

import eduardobrigido.models.Subscription;
import eduardobrigido.repository.SubscriptionRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataSubscription {

    @Bean
    CommandLineRunner initSubscriptions(SubscriptionRepository repository) {
        return args -> {
            if (repository.count() == 0) {
                repository.save(Subscription.mensalPremium());
                repository.save(Subscription.mensalMegaPremium());
                repository.save(Subscription.anualPremium());
                repository.save(Subscription.anualMegaPremium());
                System.out.println("Assinaturas salvas");
            } else {
                System.out.println("Assinaturas já existem");
            }
        };
    }
}
