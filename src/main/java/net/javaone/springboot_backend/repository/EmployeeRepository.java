package net.javaone.springboot_backend.repository;

import net.javaone.springboot_backend.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    // all CRUD database methods are inherited automatically
}
