package org.example.vtibackenddtn2509usermanagement.exception;

public class ApplicationErrors
{
    public static ApplicationException USER_USERNAME_EXISTED = new ApplicationException(400001, 400, "Username existed");
    public static ApplicationException DEPARTMENT_DEPARTMENT_EXISTED = new ApplicationException(400002, 400, "Department existed");
    public static ApplicationException NO_FIELD_FOR_SEARCHING = new ApplicationException(400003, 400, "Please enter at least one field to search");
    public static ApplicationException INVALID_DATE_RANGE = new ApplicationException(400004, 400, "Start date must be before or equal to end date");

    public static ApplicationException USER_USER_NOT_FOUND = new ApplicationException(404001, 404, "User not found!");
    public static ApplicationException DEPARTMENT_DEPARTMENT_NOT_FOUND = new ApplicationException(404002, 404, "Department not found!");
}
