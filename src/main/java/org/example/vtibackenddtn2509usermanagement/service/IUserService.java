package org.example.vtibackenddtn2509usermanagement.service;

import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.UserRes;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface IUserService
{
    Page<UserRes> getAllUser(Pageable pageable);

    UserRes createUser(UserCreateRequest user);

    UserRes updateUser(Integer id, UserUpdateRequest userUpdateRequest);

    void deleteUser(Integer id);

    UserRes findById(Integer id);

    List<UserRes> findByName(String name);

    List<UserRes> searchUser(UserSearchRequest userSearchRequest);

    List<UserRes> findUserByDepartmentName(String deptName);
}
