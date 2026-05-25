package org.example.vtibackenddtn2509usermanagement.service.impl;

import lombok.RequiredArgsConstructor;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserCreateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserSearchRequest;
import org.example.vtibackenddtn2509usermanagement.dto.request.user.UserUpdateRequest;
import org.example.vtibackenddtn2509usermanagement.dto.response.UserRes;
import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.example.vtibackenddtn2509usermanagement.entity.User;
import org.example.vtibackenddtn2509usermanagement.exception.ApplicationErrors;
import org.example.vtibackenddtn2509usermanagement.mapper.UserMapper;
import org.example.vtibackenddtn2509usermanagement.repository.IDepartmentRepository;
import org.example.vtibackenddtn2509usermanagement.repository.IUserRepository;
import org.example.vtibackenddtn2509usermanagement.service.IUserService;
import org.example.vtibackenddtn2509usermanagement.specification.UserSpecification;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements IUserService
{
    private final IUserRepository userRepository;
    private final IDepartmentRepository departmentRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserRes> getAllUser(Pageable pageable)
    {
        return userRepository.findAll(pageable).map(userMapper::to);
    }

    @Override
    public UserRes createUser(UserCreateRequest user)
    {
        Department department = findDepartmentById(user.getDepartmentId());

        return userMapper.to(userRepository.save(userMapper.fromCreate(user, department)));
    }

    @Override
    public UserRes updateUser(Integer id, UserUpdateRequest userUpdateRequest)
    {
        Department department = findDepartmentById(userUpdateRequest.getDepartmentId());

        //Check valid id
        Optional<User> existedUserById = userRepository.findById(id);
        if (existedUserById.isEmpty())
        {
            throw ApplicationErrors.USER_USER_NOT_FOUND;
        }

        User user = existedUserById.get();
        userMapper.updateFromRequest(userUpdateRequest, department, user);

        return userMapper.to(userRepository.save(user));
    }

    @Override
    public void deleteUser(Integer id) {
        Optional<User> existUserById = userRepository.findById(id);
        if (existUserById.isEmpty())
        {
            throw ApplicationErrors.USER_USER_NOT_FOUND;
        }

        userRepository.deleteById(id);
    }

    @Override
    public UserRes findById(Integer id) {
        Optional<User> existUserById = userRepository.findById(id);
        if (existUserById.isEmpty())
        {
            throw ApplicationErrors.USER_USER_NOT_FOUND;
        }

        return userMapper.to(existUserById.get());
    }

    @Override
    public List<UserRes> findByName(String name)
    {
        return userMapper.to(userRepository.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name));
    }

    @Override
    public List<UserRes> searchUser(UserSearchRequest userSearchRequest)
    {
        String username     = normalizeSearchValue(userSearchRequest.getUsername());
        String firstName    = normalizeSearchValue(userSearchRequest.getFirstName());
        String lastName     = normalizeSearchValue(userSearchRequest.getLastName());
        String role         = normalizeSearchValue(userSearchRequest.getRole());

        Specification<User> specs = Specification.where(null);

        if (username != null)
            specs = specs.and(UserSpecification.findByUsernameLike(username));

        if (firstName != null)
            specs = specs.and(UserSpecification.findByFirstNameLike(firstName));

        if (lastName != null)
            specs = specs.and(UserSpecification.findByLastNameLike(lastName));

        if (role != null)
            specs = specs.and(UserSpecification.findByRole(role));

        return userMapper.to(userRepository.findAll(specs));
    }

    private String normalizeSearchValue(String value)
    {
        if (value == null || value.isBlank())
        {
            return null;
        }
        return value.trim();
    }

    @Override
    public List<UserRes> findUserByDepartmentName(String deptName)
    {
        Department department = departmentRepository.findDepartmentByNameContainingIgnoreCase(deptName);

        if (department == null)
            throw ApplicationErrors.DEPARTMENT_DEPARTMENT_NOT_FOUND;

        Integer id = department.getId();

        return userMapper.to(userRepository.findByDepartment_Id(id));
    }

    private Department findDepartmentById(Integer departmentId)
    {
        return departmentRepository.findById(departmentId)
                .orElseThrow(() -> ApplicationErrors.DEPARTMENT_DEPARTMENT_NOT_FOUND);
    }
}
