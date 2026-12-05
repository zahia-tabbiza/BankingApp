package com.AppliBanque.Appli.infrastructure.application.config;
import com.AppliBanque.Appli.domain.model.Client;
import com.AppliBanque.Appli.domain.port.AccountRepository;
import com.AppliBanque.Appli.domain.port.ClientRepository;
import com.AppliBanque.Appli.domain.port.StockRepository;
import com.AppliBanque.Appli.domain.port.UserRepository;
import com.AppliBanque.Appli.domain.usecase.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCaseConfiguration {
    @Bean
    public CreateClient createClient(ClientRepository clientRepository){
        return new CreateClient(clientRepository);
    }
    @Bean public ListClient listClients(ClientRepository clientRepository) {
        return new ListClient(clientRepository);
    }

    @Bean CreateAccount createAccount(AccountRepository accountRepository, ClientRepository clientRepository){
        return new CreateAccount(accountRepository, clientRepository);
    }
    @Bean ListAccount listAccounts(AccountRepository accountRepository){
        return new ListAccount(accountRepository);
    }
    @Bean DeleteAccount deleteAccount(AccountRepository accountRepository, ClientRepository clientRepository){
        return new DeleteAccount(accountRepository, clientRepository);
    }
    @Bean CreateUser createUser(UserRepository userRepository, ClientRepository clientRepository){
        return new CreateUser(userRepository, clientRepository);
    }

    @Bean FindUser findUser(UserRepository userRepository){
        return new FindUser(userRepository);
    }
    @Bean ListStock listStocks(StockRepository stockRepository){ return new ListStock(stockRepository);
    }
}
