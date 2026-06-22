package com.conversor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

//excecao lancada quando o usuario digita letras no lugar de numero na URL
@ResponseStatus(HttpStatus.BAD_REQUEST)
public class UnsupportedTemperatureTargetException extends RuntimeException {

    public UnsupportedTemperatureTargetException(String mensagem) {
        super(mensagem);
    }
}
