package com.mohit.e_notes.exception;

public class ImproperFileFormatException extends  RuntimeException{

    public ImproperFileFormatException (String mssg)
    {
        super(mssg);
    }
}
