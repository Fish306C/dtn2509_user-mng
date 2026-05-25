package org.example.vtibackenddtn2509usermanagement.exception;

import lombok.Getter;

@Getter
public class ApplicationException extends RuntimeException
{
    int code;
    int httpStatus;
    public ApplicationException(int code, int httpStatus, String message)
    {
        super(message);
        this.code = code;
        this.httpStatus = httpStatus;
    }
}
