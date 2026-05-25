package org.example.vtibackenddtn2509usermanagement.repository;

import org.example.vtibackenddtn2509usermanagement.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface IUserRepository extends JpaRepository<User, Integer>, JpaSpecificationExecutor<User>
{

    User findByUsername(String username);

    List<User> findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(String firstName, String lastName);

    @Query("""
        SELECT u
        FROM User u
        WHERE (:username IS NULL OR LOWER(u.username) LIKE LOWER(CONCAT('%', :username, '%')))
          AND (:name IS NULL OR LOWER(u.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(u.lastName) LIKE LOWER(CONCAT('%', :name, '%')))
          AND (:role IS NULL OR LOWER(u.role) LIKE LOWER(CONCAT('%', :role, '%')))
        """)
    List<User> searchByAnyField(
            @Param("username") String username,
            @Param("name") String name,
            @Param("role") String role
    );




    List<User> findByFirstName(String firstName);
    //  SELECT * FROM users WHERE first_name = ?;

    List<User> findByRole(String role);
    //  SELECT * FROM users WHERE role = ?;

    User findByUsernameAndPassword(String username, String password);
    //  SELECT * FROM users WHERE username = ? AND password = ?;

    List<User> findByFirstNameOrLastName(String firstName, String lastName);
    //  SELECT * FROM users WHERE first_name = ? OR last_name = ?;

    List<User> findByUsernameContaining(String username);
    //  SELECT * FROM users WHERE username LIKE CONCAT('%', ?, '%');

    List<User> findByFirstNameStartingWith(String firstName);
    //  SELECT * FROM users WHERE first_name LIKE CONCAT(?, '%');

    List<User> findByLastNameEndingWith(String lastName);
    //  SELECT * FROM users WHERE last_name LIKE CONCAT('%', ?);

    List<User> findByDepartment_Id(Integer departmentId);
    //  SELECT * FROM users WHERE department_id = ?;

    List<User> findByDepartmentIsNull();
    //  SELECT * FROM users WHERE department_id IS NULL;

    boolean existsByUsername(String username);
    //  SELECT COUNT(*) > 0 FROM users WHERE username = ?;
}
