package com.agenticapp.repository.jpa;

import com.agenticapp.model.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {
    
    /**
     * Find employees by department
     */
    @Query("SELECT e FROM Employee e WHERE e.department.id = :departmentId")
    List<Employee> findByDepartmentId(@Param("departmentId") Long departmentId);
    
    /**
     * Find employees by salary range
     */
    @Query("SELECT e FROM Employee e WHERE e.salary BETWEEN :minSalary AND :maxSalary")
    List<Employee> findBySalaryRange(@Param("minSalary") BigDecimal minSalary, @Param("maxSalary") BigDecimal maxSalary);
    
    /**
     * Find employees by job title
     */
    List<Employee> findByJobTitleContainingIgnoreCase(String jobTitle);
    
    /**
     * Find employees hired after a specific date
     */
    List<Employee> findByHireDateAfter(LocalDate hireDate);
    
    /**
     * Find employees by manager
     */
    @Query("SELECT e FROM Employee e WHERE e.manager.id = :managerId")
    List<Employee> findByManagerId(@Param("managerId") Long managerId);
    
    /**
     * Find employees with high salaries
     */
    @Query("SELECT e FROM Employee e WHERE e.salary > :threshold ORDER BY e.salary DESC")
    List<Employee> findHighEarners(@Param("threshold") BigDecimal threshold);
    
    /**
     * Count employees by department
     */
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :departmentId")
    long countByDepartmentId(@Param("departmentId") Long departmentId);
    
    /**
     * Find employees by name (partial match)
     */
    @Query("SELECT e FROM Employee e WHERE LOWER(e.firstName) LIKE LOWER(CONCAT('%', :name, '%')) OR LOWER(e.lastName) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Employee> findByNameContainingIgnoreCase(@Param("name") String name);
    
    /**
     * Get average salary by department
     */
    @Query("SELECT AVG(e.salary) FROM Employee e WHERE e.department.id = :departmentId")
    BigDecimal getAverageSalaryByDepartment(@Param("departmentId") Long departmentId);
    
    /**
     * Find employees with specific status
     */
    List<Employee> findByStatus(String status);
}

