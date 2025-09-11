package com.agenticapp.repository.jpa;

import com.agenticapp.model.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {
    
    /**
     * Find department by name
     */
    Department findByNameIgnoreCase(String name);
    
    /**
     * Find departments by location
     */
    List<Department> findByLocationContainingIgnoreCase(String location);
    
    /**
     * Find departments with budget above threshold
     */
    @Query("SELECT d FROM Department d WHERE d.budget > :threshold")
    List<Department> findByBudgetGreaterThan(@Param("threshold") Double threshold);
    
    /**
     * Find departments by status
     */
    List<Department> findByStatus(String status);
    
    /**
     * Get department with most employees
     */
    @Query("SELECT d FROM Department d LEFT JOIN d.employees e GROUP BY d.id ORDER BY COUNT(e) DESC")
    List<Department> findDepartmentsByEmployeeCount();
    
    /**
     * Find departments by description containing text
     */
    @Query("SELECT d FROM Department d WHERE LOWER(d.description) LIKE LOWER(CONCAT('%', :searchTerm, '%'))")
    List<Department> findByDescriptionContainingIgnoreCase(@Param("searchTerm") String searchTerm);
}

