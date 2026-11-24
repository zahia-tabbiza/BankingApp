package com.AppliBanque.Appli.infrastructure.application.config;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import com.AppliBanque.Appli.domain.usecase.CreateClient;
import com.AppliBanque.Appli.domain.usecase.ListClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {
    @Bean
    public CreateClient createClient(ClientRepository clientRepository){
        return new CreateClient(clientRepository);
    }
    @Bean
    public ListClient listClients(ClientRepository clientRepository) {
        return new ListClient(clientRepository);
    }
}
