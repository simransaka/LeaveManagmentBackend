package com.employee.leaveManagement.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.employee.leaveManagement.Entity.Users;

@Repository
public interface UsersRepo extends JpaRepository<Users, Integer>{

    Optional<Users> findByEmailId(String emailId);
    List<Users> findByRole(String role);
}
