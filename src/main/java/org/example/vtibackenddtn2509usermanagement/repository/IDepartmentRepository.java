package org.example.vtibackenddtn2509usermanagement.repository;

import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.Instant;
import java.util.List;

public interface IDepartmentRepository extends JpaRepository<Department, Integer>, JpaSpecificationExecutor<Department>
{
    @EntityGraph(attributePaths = "users")
    @Query("select distinct d from Department d")
    List<Department> findAllWithUsers();

    Department findDepartmentByNameContainingIgnoreCase(String name);

    //SQL
    @Query(value = "select * from departments where name like concat('%', :name, '%')", nativeQuery = true)
    List<Department> findDepartmentByNameQuery(String name);

    @Query(value = "select d from Department d where d.name like concat('%', :name, '%')")
    List<Department> findDepartmentByNameHQL(String name);

    //HQL
    @Query("""
        SELECT d
        FROM Department d
        WHERE (:departmentName IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :departmentName, '%')))
          AND (:startDate IS NULL OR d.createdDate >= :startDate)
          AND (:endDate IS NULL OR d.createdDate < :endDate)
        """)
    List<Department> searchByAnyField(
            @Param("departmentName") String departmentName,
            @Param("startDate") Instant startDate,
            @Param("endDate") Instant endDate
    );
}
