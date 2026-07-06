package br.gov.CE.Payroll.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class loginReplyDTO {
    private String token;

    public loginReplyDTO(String token) {
        this.token = token;
    }
}

