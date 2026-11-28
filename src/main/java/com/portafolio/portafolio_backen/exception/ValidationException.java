package com.portafolio.portafolio_backen.exception;

import lombok.Getter;
import org.springframework.validation.BindingResult;

@Getter
public class ValidationException extends RuntimeException {

    private final BindingResult bindingResult;

    public ValidationException(BindingResult bindingResult) {
        super("Error de validación. Se encoontraron: " + bindingResult.getErrorCount() + " errores");
        this.bindingResult = bindingResult;
    }

}
