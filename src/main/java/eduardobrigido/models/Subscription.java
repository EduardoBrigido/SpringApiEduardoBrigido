package eduardobrigido.models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder

public class Subscription {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @NonNull
    private String nome;

    private int valor;

    @NonNull
    private String tipo;

    public static Subscription mensalPremium() {
        return Subscription.builder()
                .nome("Premium")
                .tipo("Mensal")
                .valor(15)
                .build();
    }

    public static Subscription mensalMegaPremium() {
        return Subscription.builder()
                .nome("Mega Premium")
                .tipo("Mensal")
                .valor(30)
                .build();
    }


    public static Subscription anualPremium() {
        return Subscription.builder()
                .nome("Premium S")
                .tipo("Anual")
                .valor(150)
                .build();
    }



    public static Subscription anualMegaPremium() {
        return Subscription.builder()
                .nome("Mega Premium S")
                .tipo("Anual")
                .valor(300)
                .build();
    }
 }
