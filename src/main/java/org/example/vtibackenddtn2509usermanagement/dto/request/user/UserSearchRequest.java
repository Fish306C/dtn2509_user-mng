package org.example.vtibackenddtn2509usermanagement.dto.request.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserSearchRequest
{
    private String username;
    private String firstName;
    private String lastName;
    private String role;
}
