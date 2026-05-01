package com.example.taskmanager.repository;

import com.example.taskmanager.entity.Task;
import com.example.taskmanager.entity.Users;
import com.example.taskmanager.enums.Role;
import org.apache.catalina.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;


import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {

    // by feild
    Optional<Users> findByName(String name);
    Optional<Users> findByEmail(String email);

   Optional<Users> findByRole(Role role);

    // combine of feild
   // List<Users> findByNameAndTask(String name, String task);

    // using operator
   // List<Users> findByTaskGreaterThan(int task);

    @Query("""
SELECT u FROM Users u
WHERE (:name IS NULL OR LOWER(u.name) LIKE LOWER(CONCAT('%', CAST(:name AS string), '%')))
AND (:email IS NULL OR u.email = :email)
AND (:role IS NULL OR u.role = :role)
""")
    Page<Users> searchUSER(
            @Param("name") String name,
            @Param("email") String email,
            @Param("role") Role role,
            Pageable pageable
    );


}
