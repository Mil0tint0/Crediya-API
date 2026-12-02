package co.com.crediya.api.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String correoElectronico;
    private String password;
}