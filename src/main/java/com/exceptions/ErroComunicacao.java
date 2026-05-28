package com.exceptions;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Getter
public class ErroComunicacao extends RuntimeException {
    private final String mensagem;
}
