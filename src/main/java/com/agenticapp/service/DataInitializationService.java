package com.agenticapp.service;

import com.agenticapp.model.*;
import com.agenticapp.repository.jpa.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Service
public class DataInitializationService implements CommandLineRunner {
    
    private static final Logger logger = LoggerFactory.getLogger(DataInitializationService.class);
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Override
    public void run(String... args) throws Exception {
        logger.info("Initializing sample data...");
        
        // Only initialize if no data exists
        if (departmentRepository.count() == 0) {
            initializeDepartments();
            initializeEmployees();
            initializeProducts();
            logger.info("Sample data initialization completed successfully");
        } else {
            logger.info("Sample data already exists, skipping initialization");
        }
    }
    
    private void initializeDepartments() {
        logger.info("Creating sample departments...");
        
        List<Department> departments = Arrays.asList(
            new Department("Engineering", "Software development and technical innovation", "San Francisco"),
            new Department("Sales", "Customer acquisition and revenue generation", "New York"),
            new Department("Marketing", "Brand promotion and market research", "Los Angeles"),
            new Department("HR", "Human resources and employee relations", "Chicago"),
            new Department("Finance", "Financial planning and accounting", "Boston")
        );
        
        // Set budgets
        departments.get(0).setBudget(2000000.0); // Engineering
        departments.get(1).setBudget(1500000.0); // Sales
        departments.get(2).setBudget(800000.0);  // Marketing
        departments.get(3).setBudget(500000.0);  // HR
        departments.get(4).setBudget(600000.0);  // Finance
        
        departmentRepository.saveAll(departments);
        logger.info("Created {} departments", departments.size());
    }
    
    private void initializeEmployees() {
        logger.info("Creating sample employees...");
        
        List<Department> departments = departmentRepository.findAll();
        
        List<Employee> employees = Arrays.asList(
            // Engineering Department
            new Employee("John", "Smith", "john.smith@company.com", "Senior Software Engineer", new BigDecimal("120000")),
            new Employee("Sarah", "Johnson", "sarah.johnson@company.com", "Software Engineer", new BigDecimal("95000")),
            new Employee("Mike", "Chen", "mike.chen@company.com", "Tech Lead", new BigDecimal("140000")),
            new Employee("Emily", "Davis", "emily.davis@company.com", "DevOps Engineer", new BigDecimal("110000")),
            
            // Sales Department
            new Employee("David", "Wilson", "david.wilson@company.com", "Sales Manager", new BigDecimal("100000")),
            new Employee("Lisa", "Brown", "lisa.brown@company.com", "Sales Representative", new BigDecimal("75000")),
            new Employee("Tom", "Anderson", "tom.anderson@company.com", "Account Executive", new BigDecimal("85000")),
            
            // Marketing Department
            new Employee("Jessica", "Taylor", "jessica.taylor@company.com", "Marketing Manager", new BigDecimal("90000")),
            new Employee("Alex", "Martinez", "alex.martinez@company.com", "Content Specialist", new BigDecimal("65000")),
            
            // HR Department
            new Employee("Rachel", "Garcia", "rachel.garcia@company.com", "HR Manager", new BigDecimal("85000")),
            new Employee("Kevin", "Lee", "kevin.lee@company.com", "HR Specialist", new BigDecimal("60000")),
            
            // Finance Department
            new Employee("Amanda", "White", "amanda.white@company.com", "Finance Manager", new BigDecimal("95000")),
            new Employee("Chris", "Thompson", "chris.thompson@company.com", "Financial Analyst", new BigDecimal("70000"))
        );
        
        // Assign departments
        employees.get(0).setDepartment(departments.get(0)); // Engineering
        employees.get(1).setDepartment(departments.get(0));
        employees.get(2).setDepartment(departments.get(0));
        employees.get(3).setDepartment(departments.get(0));
        
        employees.get(4).setDepartment(departments.get(1)); // Sales
        employees.get(5).setDepartment(departments.get(1));
        employees.get(6).setDepartment(departments.get(1));
        
        employees.get(7).setDepartment(departments.get(2)); // Marketing
        employees.get(8).setDepartment(departments.get(2));
        
        employees.get(9).setDepartment(departments.get(3)); // HR
        employees.get(10).setDepartment(departments.get(3));
        
        employees.get(11).setDepartment(departments.get(4)); // Finance
        employees.get(12).setDepartment(departments.get(4));
        
        // Set hire dates
        employees.forEach(emp -> emp.setHireDate(LocalDate.now().minusDays((long)(Math.random() * 1000))));
        
        employeeRepository.saveAll(employees);
        logger.info("Created {} employees", employees.size());
    }
    
    private void initializeProducts() {
        logger.info("Creating sample products...");
        
        List<Product> products = Arrays.asList(
            new Product("MacBook Pro 16-inch", "High-performance laptop for professionals", new BigDecimal("2499.99"), "Electronics"),
            new Product("iPhone 15 Pro", "Latest smartphone with advanced features", new BigDecimal("999.99"), "Electronics"),
            new Product("Samsung Galaxy S24", "Android smartphone with excellent camera", new BigDecimal("899.99"), "Electronics"),
            new Product("Dell XPS 13", "Ultrabook for business and personal use", new BigDecimal("1299.99"), "Electronics"),
            new Product("Nike Air Max 270", "Comfortable running shoes", new BigDecimal("150.00"), "Clothing"),
            new Product("Adidas Ultraboost 22", "Premium running shoes", new BigDecimal("180.00"), "Clothing"),
            new Product("Sony WH-1000XM5", "Noise-cancelling headphones", new BigDecimal("399.99"), "Electronics"),
            new Product("Apple Watch Series 9", "Smartwatch with health tracking", new BigDecimal("399.99"), "Electronics"),
            new Product("iPad Air", "Tablet for productivity and entertainment", new BigDecimal("599.99"), "Electronics"),
            new Product("Microsoft Surface Pro", "2-in-1 laptop and tablet", new BigDecimal("999.99"), "Electronics")
        );
        
        // Set additional product details
        products.get(0).setBrand("Apple");
        products.get(0).setSku("MBP16-001");
        products.get(0).setStockQuantity(25);
        products.get(0).setReorderLevel(5);
        
        products.get(1).setBrand("Apple");
        products.get(1).setSku("IP15P-001");
        products.get(1).setStockQuantity(50);
        products.get(1).setReorderLevel(10);
        
        products.get(2).setBrand("Samsung");
        products.get(2).setSku("SGS24-001");
        products.get(2).setStockQuantity(30);
        products.get(2).setReorderLevel(8);
        
        products.get(3).setBrand("Dell");
        products.get(3).setSku("DXPS13-001");
        products.get(3).setStockQuantity(15);
        products.get(3).setReorderLevel(3);
        
        products.get(4).setBrand("Nike");
        products.get(4).setSku("NAM270-001");
        products.get(4).setStockQuantity(100);
        products.get(4).setReorderLevel(20);
        
        products.get(5).setBrand("Adidas");
        products.get(5).setSku("AUB22-001");
        products.get(5).setStockQuantity(80);
        products.get(5).setReorderLevel(15);
        
        products.get(6).setBrand("Sony");
        products.get(6).setSku("SWH1000XM5-001");
        products.get(6).setStockQuantity(40);
        products.get(6).setReorderLevel(8);
        
        products.get(7).setBrand("Apple");
        products.get(7).setSku("AWS9-001");
        products.get(7).setStockQuantity(60);
        products.get(7).setReorderLevel(12);
        
        products.get(8).setBrand("Apple");
        products.get(8).setSku("IPA-001");
        products.get(8).setStockQuantity(35);
        products.get(8).setReorderLevel(7);
        
        products.get(9).setBrand("Microsoft");
        products.get(9).setSku("MSP-001");
        products.get(9).setStockQuantity(20);
        products.get(9).setReorderLevel(4);
        
        productRepository.saveAll(products);
        logger.info("Created {} products", products.size());
    }
}
