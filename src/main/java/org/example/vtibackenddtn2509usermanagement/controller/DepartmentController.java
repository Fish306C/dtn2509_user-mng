package org.example.vtibackenddtn2509usermanagement.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.vtibackenddtn2509usermanagement.common.BaseResponse;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.department.DepartmentUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.DepartmentRes;
import org.example.vtibackenddtn2509usermanagement.service.IDepartmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

@RestController
@RequestMapping("/v1/departments")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DepartmentController

{
    private static final ZoneId VIETNAM_ZONE = ZoneId.of("Asia/Ho_Chi_Minh");

    private final IDepartmentService departmentService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public BaseResponse<List<DepartmentRes>> getAllDepartment()
    {
        return new BaseResponse<>(200, departmentService.getAllDepartment(), "Get all department successfully!");
    }

    @PostMapping
    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<BaseResponse<DepartmentRes>> createDepartment(@RequestBody @Valid DepartmentCreateRequest departmentCreateRequest)
    {
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(201, departmentService.createDepartment(departmentCreateRequest), "Create department successfully!"));
    }

    @PutMapping("/{id}")
    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<DepartmentRes> updateDepartment(@RequestBody @Valid DepartmentUpdateRequest departmentUpdateRequest,
                                                       @PathVariable Integer id)
    {
        return ResponseEntity.ok(departmentService.updateDepartment(id, departmentUpdateRequest));
    }

    @DeleteMapping("/{id}")
    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<Void> deleteDepartment(@PathVariable Integer id)
    {
        departmentService.deleteDepartment(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'EMPLOYEE')")
    public BaseResponse<DepartmentRes> getDepartmentById(@PathVariable Integer id)
    {
        return new BaseResponse<>(200, departmentService.findById(id), "Department found!");
    }

    @GetMapping("find-by-name")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'EMPLOYEE')")
    public BaseResponse<List<DepartmentRes>> findByName(@RequestParam String name)
    {
        return new BaseResponse<>(200, departmentService.findByName(name), "Department found!");
    }

    @GetMapping("/search-by")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER', 'EMPLOYEE')")
    public BaseResponse<List<DepartmentRes>> searchDepartmentBy(@RequestParam(required = false) String departmentName,
                                                             @RequestParam(required = false) LocalDate startDate,
                                                             @RequestParam(required = false) LocalDate endDate)
    {
        Instant startDateInstant = toStartOfDayInstant(startDate);
        Instant endDateInstant = toStartOfDayInstant(endDate);
        DepartmentSearchRequest departmentSearchRequest = new DepartmentSearchRequest(departmentName, startDateInstant, endDateInstant);

        return new BaseResponse<>(200, departmentService.searchDepartmentBy(departmentSearchRequest), "department found!");
    }

    private Instant toStartOfDayInstant(LocalDate date)
    {
        return date == null ? null : date.atStartOfDay(VIETNAM_ZONE).toInstant();
    }
}
