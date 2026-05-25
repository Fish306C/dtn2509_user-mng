package org.example.vtibackenddtn2509usermanagement.specification;

import org.example.vtibackenddtn2509usermanagement.entity.User;
import org.springframework.data.jpa.domain.Specification;

public class UserSpecification
{
    public static Specification<User> findByUsernameLike(String username)
    {
        return (root, query, builder) -> builder.like(
                builder.lower(root.get("username")),
                contains(username)
        );
    }

    public static Specification<User> findByFirstNameLike(String firstName)
    {
        return (root, query, builder) -> builder.like(
                builder.lower(root.get("firstName")),
                contains(firstName)
        );
    }

    public static Specification<User> findByLastNameLike(String lastName)
    {
        return (root, query, builder) -> builder.like(
                builder.lower(root.get("lastName")),
                contains(lastName)
        );
    }

    public static Specification<User> findByRole(String role)
    {
        return (root, query, builder) -> builder.equal(
                builder.lower(root.get("role")),
                role.toLowerCase()
        );
    }

    private static String contains(String value)
    {
        return "%" + value.trim().toLowerCase() + "%";
    }
}
