package com.jobmatch.domain.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class LoginDTO {

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String email;

    @NotBlank(message = "Senha é obrigatória")
    private String password;

    public String getEmail(){ return email; }
    public void setEmail(String e){ this.email = e; }

    public String getPassword(){ return password; }
    public void setPassword(String p){ this.password = p; }
}
