package org.example.vtibackenddtn2509usermanagement.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.DepartmentRes;
import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.example.vtibackenddtn2509usermanagement.exception.ApplicationErrors;
import org.example.vtibackenddtn2509usermanagement.mapper.DepartmentMapper;
import org.example.vtibackenddtn2509usermanagement.repository.IDepartmentRepository;
import org.example.vtibackenddtn2509usermanagement.service.IDepartmentService;
import org.example.vtibackenddtn2509usermanagement.specification.DepartmentSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class DepartmentServiceImpl implements IDepartmentService
{
    private final IDepartmentRepository departmentRepository;
    private final DepartmentMapper departmentMapper;

    @Override
    public List<DepartmentRes> getAllDepartment()
    {
        return departmentMapper.toRes(departmentRepository.findAllWithUsers());
    }

    @Override
    public DepartmentRes createDepartment(DepartmentCreateRequest departmentCreateRequest)
    {
        //Validate
        Department existedDepartmentByName = departmentRepository.findDepartmentByNameContainingIgnoreCase(departmentCreateRequest.getName());
        if (existedDepartmentByName != null)
            throw ApplicationErrors.DEPARTMENT_DEPARTMENT_EXISTED;

        return departmentMapper.toRes(departmentRepository.save(departmentMapper.to(departmentCreateRequest)));
    }

    @Override
    public DepartmentRes updateDepartment(Integer id, DepartmentUpdateRequest departmentUpdateRequest) {
        Optional<Department> existedDepartmentById = departmentRepository.findById(id);
        if (existedDepartmentById.isEmpty())
            throw ApplicationErrors.DEPARTMENT_DEPARTMENT_EXISTED;

        Department department = existedDepartmentById.get();
        departmentMapper.updateFromRequest(departmentUpdateRequest, department);

        return departmentMapper.toRes(departmentRepository.save(department));
    }

    @Override
    public void deleteDepartment(Integer id) {
        Optional<Department> existedDepartmentById = departmentRepository.findById(id);
        if (existedDepartmentById.isEmpty())
            throw ApplicationErrors.DEPARTMENT_DEPARTMENT_NOT_FOUND;

        departmentRepository.deleteById(id);
    }

    @Override
    public DepartmentRes findById(Integer id) {
        Optional<Department> existedDepartmentById = departmentRepository.findById(id);
        if (existedDepartmentById.isEmpty())
            throw ApplicationErrors.DEPARTMENT_DEPARTMENT_NOT_FOUND;

        return departmentMapper.toRes(existedDepartmentById.get());
    }

    @Override
    public List<DepartmentRes> findByName(String name)
    {
        return departmentMapper.toRes(departmentRepository.findDepartmentByNameHQL(name));
    }


    @Override
    public List<DepartmentRes> searchDepartmentBy(DepartmentSearchRequest departmentSearchRequest)
    {
        String name         = normalizeSearchValue(departmentSearchRequest.getName());
        Instant startDate   = departmentSearchRequest.getStartDate();
        Instant endDate     = departmentSearchRequest.getEndDate();

        if (startDate != null && endDate != null && startDate.isAfter(endDate))
            throw ApplicationErrors.INVALID_DATE_RANGE;

        if (name == null && startDate == null && endDate == null)
            return departmentMapper.toRes(departmentRepository.findAllWithUsers());

        Instant endDateExclusive = (endDate == null) ? null : endDate.plus(1, ChronoUnit.DAYS);

        Specification<Department> specs = Specification.where(null);

        if (name != null)
            specs = specs.and(DepartmentSpecification.findByName(name));

        if (startDate != null)
            specs = specs.and(DepartmentSpecification.findByCreatedDateGreaterThanOrEqual(startDate));

        if (endDateExclusive != null)
            specs = specs.and(DepartmentSpecification.findByCreatedDateLessThan(endDateExclusive));

        return departmentMapper.toRes(departmentRepository.findAll(specs));
    }

    private String normalizeSearchValue(String value)
    {
        if (value == null || value.isBlank())
        {
            return null;
        }
        return value.trim();
    }

}
