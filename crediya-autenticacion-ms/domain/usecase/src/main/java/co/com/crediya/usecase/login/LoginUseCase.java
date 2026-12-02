package co.com.crediya.usecase.login;

import co.com.crediya.model.exceptions.BusinessException;
import co.com.crediya.model.security.PasswordGateway;
import co.com.crediya.model.security.TokenGateway;
import co.com.crediya.model.user.User;
import co.com.crediya.model.user.gateways.UserRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordGateway passwordGateway;
    private final TokenGateway tokenGateway;

    public String login(String correo, String password) {
        User user = userRepository.findByCorreo(correo);

        if (user == null || !passwordGateway.matches(password, user.getPassword())) {
            throw new BusinessException("Credenciales incorrectas");
        }

        return tokenGateway.generateToken(user.getCorreoElectronico(), user.getRoleNombre());
    }
}