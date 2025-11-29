package com.jobmatch.domain.vo;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class EmailVO {

    @NotBlank(message = "Email é obrigatório")
    @Email(message = "Email inválido")
    private String value;

    public EmailVO() {}

    public EmailVO(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
