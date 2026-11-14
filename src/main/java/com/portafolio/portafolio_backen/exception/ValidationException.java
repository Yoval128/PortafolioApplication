package com.portafolio.portafolio_backen.exception;

import org.springframework.validation.BindingResult;

public class ValidationException extends RuntimeException {

    private final BindingResult bindingResult;

    public ValidationException(BindingResult bindingResult) {
        super("Error de validación. Se encoontraron: " + bindingResult.getErrorCount() + "Erores");
        this.bindingResult = bindingResult;
    }
}
