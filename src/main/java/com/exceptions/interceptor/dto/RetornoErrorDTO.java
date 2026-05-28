package com.exceptions.interceptor.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RetornoErrorDTO {
    private String message;
    private Integer statusCode;
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private List<String> errors = new ArrayList<>();

    public RetornoErrorDTO(String message, Integer statusCode) {
        super();
        this.message = message;
        this.statusCode = statusCode;
    }

    public HashMap<String, RetornoErrorDTO> normalize() {
        var resposta = new HashMap<String, RetornoErrorDTO>();
        resposta.put("error", this);
        return resposta;
    }
}