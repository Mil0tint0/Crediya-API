package co.com.crediya.config;

import co.com.crediya.model.security.PasswordGateway;
import co.com.crediya.model.security.TokenGateway;
import co.com.crediya.model.user.gateways.UserRepository;
import co.com.crediya.usecase.login.LoginUseCase;
import co.com.crediya.usecase.register.RegisterUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UseCasesConfig {

        @Bean
        public RegisterUseCase registerUseCase(UserRepository userRepository, PasswordGateway passwordGateway) {
                return new RegisterUseCase(userRepository, passwordGateway);
        }

        @Bean
        public LoginUseCase loginUseCase(UserRepository userRepository, PasswordGateway passwordGateway, TokenGateway tokenGateway) {
                return new LoginUseCase(userRepository, passwordGateway, tokenGateway);
        }
}