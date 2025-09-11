package com.agenticapp.service;

import com.agenticapp.model.QueryResult;
import java.util.List;

public interface DatabaseQueryService {
    
    /**
     * Execute a natural language query against the database
     */
    List<QueryResult> executeNaturalLanguageQuery(String naturalLanguageQuery);
    
    /**
     * Execute a specific SQL query
     */
    List<QueryResult> executeSqlQuery(String sqlQuery);
    
    /**
     * Get database schema information
     */
    String getDatabaseSchema();
    
    /**
     * Get available tables and their columns
     */
    String getTableInformation();
    
    /**
     * Validate and suggest improvements for a query
     */
    String validateQuery(String query);
}

