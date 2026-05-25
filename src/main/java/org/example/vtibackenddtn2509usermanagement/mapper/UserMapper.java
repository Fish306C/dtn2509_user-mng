package org.example.vtibackenddtn2509usermanagement.mapper;

import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.UserRes;
import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.example.vtibackenddtn2509usermanagement.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UserMapper
{
    @Mapping(target = "departmentId", source = "department.id")
    @Mapping(target = "departmentName", source = "department.name")
    UserRes to (User user);

    List<UserRes> to (List<User> userList);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "department", source = "department")
    User fromCreate(UserCreateRequest userCreateRequest, Department department);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "username", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "department", source = "department")
    void updateFromRequest(UserUpdateRequest userUpdateRequest, Department department, @MappingTarget User user);
}
