package org.example.vtibackenddtn2509usermanagement.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.vtibackenddtn2509usermanagement.common.BaseResponse;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.LoginRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.UserRes;
import org.example.vtibackenddtn2509usermanagement.service.IUserService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/users")
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserController
{

    // Xác thực :authen => fail 401: lỗi unauthen
    // Phân quyền: author => fail 403: lỗi unauthor, phải đi qua xác thực

    private final IUserService userService;

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<BaseResponse<List<UserRes>>> getAllUser(Pageable pageable)
    {
        Page<UserRes> userPage = userService.getAllUser(pageable);
        return ResponseEntity.ok(BaseResponse.toPage(null, "Get users successfully!", userPage));
    }

    @PostMapping
    @Transactional
    public ResponseEntity<BaseResponse<UserRes>> create(@RequestBody @Valid UserCreateRequest user) {
        // => 201
        return ResponseEntity.status(HttpStatus.CREATED).body(new BaseResponse<>(201, userService.createUser(user), "User created succesfully!"));
    }

    @PutMapping("/{id}")
    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<BaseResponse<UserRes>> update(@RequestBody @Valid UserUpdateRequest userUpdateRequest,
                                        @PathVariable Integer id) {
        return ResponseEntity.ok(new BaseResponse<>(200, userService.updateUser(id, userUpdateRequest), "Update user date successfully!"));
    }

    @DeleteMapping("{id}")
    @Transactional
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public ResponseEntity<BaseResponse<Void>> deleteUser(@PathVariable Integer id)
    {
        // => 204
        userService.deleteUser(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(new BaseResponse<>(204, null, "Delete user successfully!"));
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public BaseResponse<UserRes> getUserById(@PathVariable Integer id)
    {
        return new BaseResponse<>(200, userService.findById(id), "User existed!");
    }

    @GetMapping("/find-by-name")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public BaseResponse<List<UserRes>> findUserByName(@RequestParam String name)
    {
        return new BaseResponse<>(200, userService.findByName(name), "User(s) found!");
    }

    @GetMapping("/search-by")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public BaseResponse<List<UserRes>> findUserBy(UserSearchRequest userSearchRequest)
    {
        return new BaseResponse<>(200, userService.searchUser(userSearchRequest), "User(s) found!");
    }

    @GetMapping("/find-by-department-name")
    @PreAuthorize("hasAnyRole('ADMIN', 'MANAGER')")
    public BaseResponse<List<UserRes>> findUserByDepartmentName(@RequestParam String departmentName)
    {
        return new BaseResponse<>(200, userService.findUserByDepartmentName(departmentName), "User(s) found!");
    }

    @GetMapping
    public String login(LoginRequest loginRequest)
    {
        return "ok";
    }
}
