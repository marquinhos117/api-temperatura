package com.conversor.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.Date;

//classe global que intercepta os erros da aplicacao
@ControllerAdvice
public class CustomizedResponseEntityExceptionHandler extends ResponseEntityExceptionHandler {

    //captura quando o usuario manda algo que nao e numero na URL, retorna 400
    @ExceptionHandler(UnsupportedTemperatureTargetException.class)
    public ResponseEntity<ExceptionResponse> handleUnsupportedTemperatureTarget(
            UnsupportedTemperatureTargetException ex, WebRequest request) {

        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(resposta, HttpStatus.BAD_REQUEST);
    }

    //captura qualquer outro erro nao previsto, retorna 500
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> handleGenericException(
            Exception ex, WebRequest request) {

        ExceptionResponse resposta = new ExceptionResponse(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(resposta, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
