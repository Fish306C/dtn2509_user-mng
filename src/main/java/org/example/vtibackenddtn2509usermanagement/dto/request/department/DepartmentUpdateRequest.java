package org.example.vtibackenddtn2509usermanagement.dto.request.department;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DepartmentUpdateRequest
{
    @NotBlank
    private String name;
}
