package com.agenticapp.service.impl;

import com.agenticapp.model.*;
import com.agenticapp.repository.jpa.*;
import com.agenticapp.service.DatabaseQueryService;
import com.agenticapp.service.AiServiceRouter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class DatabaseQueryServiceImpl implements DatabaseQueryService {
    
    private static final Logger logger = LoggerFactory.getLogger(DatabaseQueryServiceImpl.class);
    
    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private DepartmentRepository departmentRepository;
    
    @Autowired
    private ProductRepository productRepository;
    
    @Autowired
    private AiServiceRouter aiServiceRouter;
    
    @Override
    @Transactional(readOnly = true)
    public List<QueryResult> executeNaturalLanguageQuery(String naturalLanguageQuery) {
        logger.info("Executing natural language query: {}", naturalLanguageQuery);
        
        try {
            // Use AI to understand the query intent and generate appropriate database queries
            String systemMessage = "You are a database query expert. Analyze the natural language query and determine what database information is being requested. " +
                    "Respond with a JSON object containing: {\"queryType\": \"employee|department|product|mixed\", \"intent\": \"description of what user wants\", \"suggestedQueries\": [\"list of specific queries to run\"]}";
            
            String userMessage = "Natural language query: " + naturalLanguageQuery + "\n\n" +
                    "Available database tables:\n" +
                    "- employees (id, firstName, lastName, email, jobTitle, salary, department, hireDate, status)\n" +
                    "- departments (id, name, description, location, budget, status)\n" +
                    "- products (id, name, description, price, category, brand, stockQuantity, status)\n" +
                    "- queries (id, queryText, queryType, status, createdAt)\n" +
                    "- query_results (id, content, source, confidenceScore, relevanceScore)";
            
            String aiResponse = aiServiceRouter.sendChatCompletion(systemMessage, userMessage);
            
            // Parse AI response and execute appropriate queries
            return executeQueriesBasedOnIntent(naturalLanguageQuery, aiResponse);
            
        } catch (Exception e) {
            logger.error("Error executing natural language query: {}", e.getMessage(), e);
            return List.of(createErrorResult("Error processing natural language query: " + e.getMessage()));
        }
    }
    
    @Override
    public List<QueryResult> executeSqlQuery(String sqlQuery) {
        logger.info("Executing SQL query: {}", sqlQuery);
        
        try {
            // For security, we'll only allow SELECT queries and use JPA methods instead of raw SQL
            // In a real implementation, you'd want to parse and validate the SQL
            
            List<QueryResult> results = new ArrayList<>();
            
            // This is a simplified approach - in production, you'd want proper SQL parsing
            if (sqlQuery.toLowerCase().contains("select") && sqlQuery.toLowerCase().contains("employee")) {
                results.addAll(queryEmployees(sqlQuery));
            } else if (sqlQuery.toLowerCase().contains("select") && sqlQuery.toLowerCase().contains("department")) {
                results.addAll(queryDepartments(sqlQuery));
            } else if (sqlQuery.toLowerCase().contains("select") && sqlQuery.toLowerCase().contains("product")) {
                results.addAll(queryProducts(sqlQuery));
            } else {
                results.add(createErrorResult("Unsupported SQL query. Please use natural language queries or contact support."));
            }
            
            return results;
            
        } catch (Exception e) {
            logger.error("Error executing SQL query: {}", e.getMessage(), e);
            return List.of(createErrorResult("Error executing SQL query: " + e.getMessage()));
        }
    }
    
    @Override
    public String getDatabaseSchema() {
        return """
                Database Schema:
                
                Tables:
                1. employees
                   - id (BIGINT, PRIMARY KEY)
                   - firstName (VARCHAR(100))
                   - lastName (VARCHAR(100))
                   - email (VARCHAR(200))
                   - phone (VARCHAR(20))
                   - hireDate (DATE)
                   - salary (DECIMAL(10,2))
                   - department_id (BIGINT, FOREIGN KEY)
                   - manager_id (BIGINT, FOREIGN KEY)
                   - jobTitle (VARCHAR(100))
                   - status (VARCHAR(50))
                
                2. departments
                   - id (BIGINT, PRIMARY KEY)
                   - name (VARCHAR(100))
                   - description (VARCHAR(500))
                   - location (VARCHAR(100))
                   - budget (DOUBLE)
                   - manager_id (BIGINT, FOREIGN KEY)
                   - status (VARCHAR(50))
                
                3. products
                   - id (BIGINT, PRIMARY KEY)
                   - name (VARCHAR(200))
                   - description (VARCHAR(1000))
                   - price (DECIMAL(10,2))
                   - category (VARCHAR(50))
                   - brand (VARCHAR(100))
                   - sku (VARCHAR(50))
                   - stockQuantity (INTEGER)
                   - reorderLevel (INTEGER)
                   - status (VARCHAR(50))
                   - createdAt (TIMESTAMP)
                   - updatedAt (TIMESTAMP)
                
                4. queries
                   - id (UUID, PRIMARY KEY)
                   - queryText (VARCHAR(2000))
                   - queryType (VARCHAR(50))
                   - status (VARCHAR(50))
                   - createdAt (TIMESTAMP)
                   - completedAt (TIMESTAMP)
                   - confidenceScore (INTEGER)
                
                5. query_results
                   - id (UUID, PRIMARY KEY)
                   - query_id (UUID, FOREIGN KEY)
                   - content (VARCHAR(5000))
                   - source (VARCHAR(50))
                   - confidenceScore (DOUBLE)
                   - relevanceScore (DOUBLE)
                   - retrievedAt (TIMESTAMP)
                """;
    }
    
    @Override
    public String getTableInformation() {
        return """
                Available Tables and Sample Queries:
                
                EMPLOYEES:
                - Find all employees: "Show me all employees"
                - Find by department: "List employees in Engineering department"
                - Find by salary: "Show employees earning more than $80,000"
                - Find by job title: "List all managers"
                - Find by hire date: "Show employees hired this year"
                
                DEPARTMENTS:
                - List all departments: "Show me all departments"
                - Find by location: "List departments in New York"
                - Find by budget: "Show departments with budget over $1M"
                - Department details: "Tell me about the Engineering department"
                
                PRODUCTS:
                - List all products: "Show me all products"
                - Find by category: "List electronics products"
                - Find by price: "Show products under $100"
                - Find by brand: "List Apple products"
                - Low stock: "Show products with low stock"
                
                MIXED QUERIES:
                - "Show me the highest paid employees in each department"
                - "List products and their categories"
                - "Show department budgets and employee counts"
                """;
    }
    
    @Override
    public String validateQuery(String query) {
        try {
            String systemMessage = "You are a database query validator. Analyze the query and provide feedback on: " +
                    "1. Query clarity and specificity\n" +
                    "2. Potential performance issues\n" +
                    "3. Suggested improvements\n" +
                    "4. Alternative ways to phrase the query";
            
            String userMessage = "Query to validate: " + query + "\n\n" + getTableInformation();
            
            return aiServiceRouter.sendChatCompletion(systemMessage, userMessage);
            
        } catch (Exception e) {
            logger.error("Error validating query: {}", e.getMessage(), e);
            return "Error validating query: " + e.getMessage();
        }
    }
    
    // Private helper methods
    
    private List<QueryResult> executeQueriesBasedOnIntent(String originalQuery, String aiResponse) {
        List<QueryResult> results = new ArrayList<>();
        
        try {
            // Parse AI response to determine query type and intent
            String queryType = extractJsonValue(aiResponse, "queryType");
            String intent = extractJsonValue(aiResponse, "intent");
            
            logger.info("Detected query type: {}, intent: {}", queryType, intent);
            
            // Execute appropriate queries based on type
            switch (queryType.toLowerCase()) {
                case "employee" -> results.addAll(queryEmployees(originalQuery));
                case "department" -> results.addAll(queryDepartments(originalQuery));
                case "product" -> results.addAll(queryProducts(originalQuery));
                case "mixed" -> {
                    results.addAll(queryEmployees(originalQuery));
                    results.addAll(queryDepartments(originalQuery));
                    results.addAll(queryProducts(originalQuery));
                }
                default -> results.addAll(queryEmployees(originalQuery));
            }
            
            // If no results found, try a broader search
            if (results.isEmpty()) {
                results.addAll(queryEmployees(originalQuery));
                results.addAll(queryDepartments(originalQuery));
                results.addAll(queryProducts(originalQuery));
            }
            
        } catch (Exception e) {
            logger.error("Error executing queries based on intent: {}", e.getMessage(), e);
            results.add(createErrorResult("Error processing query: " + e.getMessage()));
        }
        
        return results;
    }
    
    private List<QueryResult> queryEmployees(String query) {
        List<QueryResult> results = new ArrayList<>();
        
        try {
            String lowerQuery = query.toLowerCase();
            
            // Query by salary
            if (lowerQuery.contains("salary") || lowerQuery.contains("earning") || lowerQuery.contains("paid")) {
                if (lowerQuery.contains("high") || lowerQuery.contains("more than") || lowerQuery.contains("above")) {
                    List<Employee> employees = employeeRepository.findHighEarners(new BigDecimal("80000"));
                    results.add(createEmployeeResult("High-earning employees", employees));
                } else if (lowerQuery.contains("low") || lowerQuery.contains("less than") || lowerQuery.contains("below")) {
                    List<Employee> employees = employeeRepository.findBySalaryRange(BigDecimal.ZERO, new BigDecimal("50000"));
                    results.add(createEmployeeResult("Lower-earning employees", employees));
                }
            }
            
            // Query by department
            if (lowerQuery.contains("department") || lowerQuery.contains("team")) {
                List<Department> departments = departmentRepository.findAll();
                for (Department dept : departments) {
                    if (lowerQuery.contains(dept.getName().toLowerCase())) {
                        List<Employee> employees = employeeRepository.findByDepartmentId(dept.getId());
                        results.add(createEmployeeResult("Employees in " + dept.getName(), employees));
                    }
                }
            }
            
            // Query by job title
            if (lowerQuery.contains("manager") || lowerQuery.contains("director") || lowerQuery.contains("engineer")) {
                List<Employee> employees = employeeRepository.findByJobTitleContainingIgnoreCase("manager");
                results.add(createEmployeeResult("Managers", employees));
            }
            
            // Query by hire date
            if (lowerQuery.contains("hired") || lowerQuery.contains("hire date")) {
                List<Employee> employees = employeeRepository.findByHireDateAfter(LocalDate.now().minusYears(1));
                results.add(createEmployeeResult("Recently hired employees", employees));
            }
            
            // Query for employee count - check this first
            if (lowerQuery.contains("how many") || lowerQuery.contains("count")) {
                long employeeCount = employeeRepository.count();
                QueryResult countResult = new QueryResult();
                countResult.setSource(QueryResult.ResultSource.DATABASE);
                countResult.setContent("You have " + employeeCount + " employees in your database.");
                countResult.setRelevanceScore(1.0);
                countResult.setMetadata("Employee count from database");
                results.add(countResult);
                return results; // Return early for count queries
            }
            
            // General employee query - only if no other queries matched
            if (results.isEmpty()) {
                List<Employee> employees = employeeRepository.findAll();
                results.add(createEmployeeResult("All employees", employees));
            }
            
        } catch (Exception e) {
            logger.error("Error querying employees: {}", e.getMessage(), e);
            results.add(createErrorResult("Error querying employees: " + e.getMessage()));
        }
        
        return results;
    }
    
    private List<QueryResult> queryDepartments(String query) {
        List<QueryResult> results = new ArrayList<>();
        
        try {
            String lowerQuery = query.toLowerCase();
            
            // Query by location
            if (lowerQuery.contains("location") || lowerQuery.contains("office")) {
                List<Department> departments = departmentRepository.findAll();
                for (Department dept : departments) {
                    if (dept.getLocation() != null && lowerQuery.contains(dept.getLocation().toLowerCase())) {
                        results.add(createDepartmentResult("Departments in " + dept.getLocation(), List.of(dept)));
                    }
                }
            }
            
            // Query by budget
            if (lowerQuery.contains("budget")) {
                List<Department> departments = departmentRepository.findByBudgetGreaterThan(100000.0);
                results.add(createDepartmentResult("Departments with high budgets", departments));
            }
            
            // General department query
            if (results.isEmpty()) {
                List<Department> departments = departmentRepository.findAll();
                results.add(createDepartmentResult("All departments", departments));
            }
            
        } catch (Exception e) {
            logger.error("Error querying departments: {}", e.getMessage(), e);
            results.add(createErrorResult("Error querying departments: " + e.getMessage()));
        }
        
        return results;
    }
    
    private List<QueryResult> queryProducts(String query) {
        List<QueryResult> results = new ArrayList<>();
        
        try {
            String lowerQuery = query.toLowerCase();
            
            // Query by category
            if (lowerQuery.contains("category") || lowerQuery.contains("electronics") || lowerQuery.contains("clothing")) {
                List<Product> products = productRepository.findByCategoryIgnoreCase("Electronics");
                results.add(createProductResult("Electronics products", products));
            }
            
            // Query by price
            if (lowerQuery.contains("price") || lowerQuery.contains("cost") || lowerQuery.contains("expensive")) {
                List<Product> products = productRepository.findMostExpensiveProducts();
                results.add(createProductResult("Most expensive products", products));
            }
            
            // Query by brand
            if (lowerQuery.contains("brand") || lowerQuery.contains("apple") || lowerQuery.contains("samsung")) {
                List<Product> products = productRepository.findByBrandIgnoreCase("Apple");
                results.add(createProductResult("Apple products", products));
            }
            
            // Query by stock
            if (lowerQuery.contains("stock") || lowerQuery.contains("inventory")) {
                List<Product> products = productRepository.findLowStockProducts();
                results.add(createProductResult("Products with low stock", products));
            }
            
            // General product query
            if (results.isEmpty()) {
                List<Product> products = productRepository.findAll();
                results.add(createProductResult("All products", products));
            }
            
        } catch (Exception e) {
            logger.error("Error querying products: {}", e.getMessage(), e);
            results.add(createErrorResult("Error querying products: " + e.getMessage()));
        }
        
        return results;
    }
    
    private QueryResult createEmployeeResult(String title, List<Employee> employees) {
        QueryResult result = new QueryResult();
        result.setSource(QueryResult.ResultSource.DATABASE);
        result.setRelevanceScore(0.9);
        
        if (employees.isEmpty()) {
            result.setContent("No employees found matching the criteria.");
        } else {
            StringBuilder content = new StringBuilder(title + ":\n\n");
            for (Employee emp : employees) {
                content.append("• ").append(emp.getFullName())
                       .append(" - ").append(emp.getJobTitle())
                       .append(" - $").append(emp.getSalary());
                
                // Safely access department name
                try {
                    String deptName = emp.getDepartment() != null ? emp.getDepartment().getName() : "No Department";
                    content.append(" - ").append(deptName);
                } catch (Exception e) {
                    content.append(" - Department: N/A");
                }
                content.append("\n");
            }
            result.setContent(content.toString());
        }
        
        result.setMetadata("Employee data from database");
        return result;
    }
    
    private QueryResult createDepartmentResult(String title, List<Department> departments) {
        QueryResult result = new QueryResult();
        result.setSource(QueryResult.ResultSource.DATABASE);
        result.setRelevanceScore(0.9);
        
        if (departments.isEmpty()) {
            result.setContent("No departments found matching the criteria.");
        } else {
            StringBuilder content = new StringBuilder(title + ":\n\n");
            for (Department dept : departments) {
                content.append("• ").append(dept.getName())
                       .append(" - ").append(dept.getDescription())
                       .append(" - ").append(dept.getLocation())
                       .append(" - Budget: $").append(dept.getBudget() != null ? dept.getBudget() : "N/A")
                       .append("\n");
            }
            result.setContent(content.toString());
        }
        
        result.setMetadata("Department data from database");
        return result;
    }
    
    private QueryResult createProductResult(String title, List<Product> products) {
        QueryResult result = new QueryResult();
        result.setSource(QueryResult.ResultSource.DATABASE);
        result.setRelevanceScore(0.9);
        
        if (products.isEmpty()) {
            result.setContent("No products found matching the criteria.");
        } else {
            StringBuilder content = new StringBuilder(title + ":\n\n");
            for (Product prod : products) {
                content.append("• ").append(prod.getName())
                       .append(" - ").append(prod.getCategory())
                       .append(" - $").append(prod.getPrice())
                       .append(" - Stock: ").append(prod.getStockQuantity())
                       .append("\n");
            }
            result.setContent(content.toString());
        }
        
        result.setMetadata("Product data from database");
        return result;
    }
    
    private QueryResult createErrorResult(String errorMessage) {
        QueryResult result = new QueryResult();
        result.setSource(QueryResult.ResultSource.DATABASE);
        result.setContent(errorMessage);
        result.setRelevanceScore(0.0);
        result.setStatus(QueryResult.ResultStatus.REJECTED);
        return result;
    }
    
    private String extractJsonValue(String json, String key) {
        try {
            String pattern = "\"" + key + "\"\\s*:\\s*\"([^\"]+)\"";
            java.util.regex.Pattern p = java.util.regex.Pattern.compile(pattern);
            java.util.regex.Matcher m = p.matcher(json);
            if (m.find()) {
                return m.group(1);
            }
        } catch (Exception e) {
            logger.warn("Failed to extract JSON value for key {}: {}", key, e.getMessage());
        }
        return "unknown";
    }
}
