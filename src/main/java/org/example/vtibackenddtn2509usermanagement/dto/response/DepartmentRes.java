package org.example.vtibackenddtn2509usermanagement.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DepartmentRes
{
    private Integer id;
    private String name;
    private Instant createdDate;
    private List<UserRes> users;
}
