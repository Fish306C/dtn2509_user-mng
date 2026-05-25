package org.example.vtibackenddtn2509usermanagement.specification;

import org.example.vtibackenddtn2509usermanagement.entity.Department;
import org.springframework.data.jpa.domain.Specification;

import java.time.Instant;

public class DepartmentSpecification
{
    public static Specification<Department> findByName(String deptName)
    {
        return (root, query, builder) -> builder.like(
                builder.lower(root.get("name")),
                contains(deptName)
        );
    }

    public static Specification<Department> findByCreatedDateGreaterThanOrEqual(Instant startDate)
    {
        return (root, query, builder) -> builder.greaterThanOrEqualTo(
                root.<Instant>get("createdDate"),
                startDate
        );
    }

    public static Specification<Department> findByCreatedDateLessThan(Instant endDate)
    {
        return (root, query, builder) -> builder.lessThan(
                root.<Instant>get("createdDate"),
                endDate
        );
    }

    private static String contains(String value)
    {
        return "%" + value.trim().toLowerCase() + "%";
    }
}
