package org.javagirlsjug.registration.members.application.usecases.exceptions;

public class UserAlreadyRegisteredException extends RuntimeException{

    public UserAlreadyRegisteredException(String msg){
        super(msg);
    }
}