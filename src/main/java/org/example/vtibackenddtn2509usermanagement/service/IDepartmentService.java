package org.example.vtibackenddtn2509usermanagement.service;

import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.DepartmentRes;

import java.util.List;

public interface IDepartmentService
{
    List<DepartmentRes> getAllDepartment();

    DepartmentRes createDepartment(DepartmentCreateRequest departmentCreateRequest);

    DepartmentRes updateDepartment(Integer id, DepartmentUpdateRequest departmentUpdateRequest);

    void deleteDepartment(Integer id);

    DepartmentRes findById(Integer id);

    List<DepartmentRes> findByName(String name);

    List<DepartmentRes> searchDepartmentBy(DepartmentSearchRequest departmentSearchRequest);

}
