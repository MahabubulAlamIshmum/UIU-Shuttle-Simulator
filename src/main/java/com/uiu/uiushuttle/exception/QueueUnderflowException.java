package com.uiu.uiushuttle.exception;

// OOP: Custom Exception — thrown when someone tries to board from an empty queue
public class QueueUnderflowException extends RuntimeException {
    public QueueUnderflowException(String message) {
        super(message);
    }
}