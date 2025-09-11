package com.agenticapp.controller;

import com.agenticapp.model.QueryResult;
import com.agenticapp.service.DatabaseQueryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@RestController
@RequestMapping("/api/v1/database")
@CrossOrigin(origins = "*")
public class DatabaseQueryController {
    
    private static final Logger logger = LoggerFactory.getLogger(DatabaseQueryController.class);
    
    @Autowired
    private DatabaseQueryService databaseQueryService;
    
    /**
     * Execute a natural language database query
     */
    @PostMapping("/query")
    public ResponseEntity<List<QueryResult>> executeQuery(@RequestBody DatabaseQueryRequest request) {
        logger.info("Received database query: {}", request.getQuery());
        
        try {
            List<QueryResult> results = databaseQueryService.executeNaturalLanguageQuery(request.getQuery());
            return ResponseEntity.ok(results);
        } catch (Exception e) {
            logger.error("Error executing database query: {}", e.getMessage(), e);
            return ResponseEntity.status(500).build();
        }
    }
    
    /**
     * Execute a SQL query (limited to SELECT statements)
     */
    @PostMapping("/sql")
    public ResponseEntity<List<QueryResult>> executeSqlQuery(@RequestBody SqlQueryRequest request) {
        logger.info("Received SQL query: {}", request.getSql());
        
        try {
            List<QueryResult> results = databaseQueryService.executeSqlQuery(request.getSql());
            return ResponseEntity.ok(results);
        } catch (Exception e) {
            logger.error("Error executing SQL query: {}", e.getMessage(), e);
            return ResponseEntity.status(500).build();
        }
    }
    
    /**
     * Get database schema information
     */
    @GetMapping("/schema")
    public ResponseEntity<String> getSchema() {
        try {
            String schema = databaseQueryService.getDatabaseSchema();
            return ResponseEntity.ok(schema);
        } catch (Exception e) {
            logger.error("Error getting database schema: {}", e.getMessage(), e);
            return ResponseEntity.status(500).build();
        }
    }
    
    /**
     * Get table information and sample queries
     */
    @GetMapping("/tables")
    public ResponseEntity<String> getTableInformation() {
        try {
            String tableInfo = databaseQueryService.getTableInformation();
            return ResponseEntity.ok(tableInfo);
        } catch (Exception e) {
            logger.error("Error getting table information: {}", e.getMessage(), e);
            return ResponseEntity.status(500).build();
        }
    }
    
    /**
     * Validate a query and get suggestions
     */
    @PostMapping("/validate")
    public ResponseEntity<String> validateQuery(@RequestBody DatabaseQueryRequest request) {
        logger.info("Validating query: {}", request.getQuery());
        
        try {
            String validation = databaseQueryService.validateQuery(request.getQuery());
            return ResponseEntity.ok(validation);
        } catch (Exception e) {
            logger.error("Error validating query: {}", e.getMessage(), e);
            return ResponseEntity.status(500).build();
        }
    }
    
    // Request DTOs
    public static class DatabaseQueryRequest {
        private String query;
        
        public String getQuery() { return query; }
        public void setQuery(String query) { this.query = query; }
    }
    
    public static class SqlQueryRequest {
        private String sql;
        
        public String getSql() { return sql; }
        public void setSql(String sql) { this.sql = sql; }
    }
}

