package com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.exception;

import com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.exception.BadRequestException;
import com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.exception.ConflictException;
import com.istlc.backend.productos_ALPC.productos_api_ALPC.producto.exception.ResourceNotFoundException;

public class BadRequestException extends RuntimeException {
    public BadRequestException(String message) {
        super(message);
    }
}
