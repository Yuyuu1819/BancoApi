package com.example.BancoApi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

//CONTROLADOR PARA EXCEPCIONES EN LUGAR DE REQUESTS
@ControllerAdvice //INTERPRETA EXCEPCIONES
public class GlobalExceptionHandler extends RuntimeException {
  @ExceptionHandler(CaracterFaltante.class) //DEFINE CUAL MANEJA
      public ResponseEntity<String> handleCaracterFaltante(CaracterFaltante caracterFaltante){ //PARAMETRO
        return new ResponseEntity<>(caracterFaltante.getMessage(), HttpStatus.BAD_REQUEST); //ESTATUS CODE
      }
}
