package org.example.vtibackenddtn2509usermanagement.mapper;

import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.DepartmentRes;
import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface DepartmentMapper
{
    DepartmentRes toRes(Department department);

    List<DepartmentRes> toRes(List<Department> departments);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "users", ignore = true)
    @Mapping(target = "createdDate", expression = "java(java.time.Instant.now())")
    Department to(DepartmentCreateRequest departmentCreateRequest);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "createdDate", ignore = true)
    @Mapping(target = "users", ignore = true)
    void updateFromRequest(DepartmentUpdateRequest departmentUpdateRequest, @MappingTarget Department department);
}
