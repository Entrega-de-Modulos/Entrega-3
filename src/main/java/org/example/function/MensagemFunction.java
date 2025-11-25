package org.example.function;

import org.example.function.dto.Mensagem;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import java.util.function.Consumer;

@Component
public class MensagemFunction {
    @Bean
    public Consumer<Mensagem> mensagemConsumer() {
        return order -> {
            System.out.println("Mensagem recebida: " + order);
        };
    }
}
