package com.warrantywise.productservice.exception;

public class DuplicateSerialNumberException extends RuntimeException{
    public DuplicateSerialNumberException(String msg){
        super(msg);
    }
}
