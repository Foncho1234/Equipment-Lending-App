package org.example.communityequipmentlendingsystemm;

public class InvalidInputException extends Exception{
    public InvalidInputException(){
        super("Invalid input");
    }
    public InvalidInputException(String message){
        super(message);
    }
    public InvalidInputException(String message, Throwable cause){
        super(message, cause);
    }
}