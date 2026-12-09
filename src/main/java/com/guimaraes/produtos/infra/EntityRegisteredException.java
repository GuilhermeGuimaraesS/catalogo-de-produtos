package com.guimaraes.produtos.infra;

public class EntityRegisteredException extends RuntimeException{

    public EntityRegisteredException(String message) {
        super(message);
    }
}
