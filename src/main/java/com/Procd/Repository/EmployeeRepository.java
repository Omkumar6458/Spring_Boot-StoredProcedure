package com.Procd.Repository;

import java.util.HashMap;
import java.util.Map;

import org.springframework.stereotype.Repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.PersistenceContext;
import jakarta.persistence.StoredProcedureQuery;

@Repository
public class EmployeeRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public Map<String, Object> calculateBonus(Integer empno) {
        StoredProcedureQuery query = entityManager
            .createStoredProcedureQuery("calculateBonus");

        // Register parameters
        query.registerStoredProcedureParameter("eno", Integer.class, ParameterMode.IN);
        query.registerStoredProcedureParameter("emp_name", String.class, ParameterMode.OUT);
        query.registerStoredProcedureParameter("bonus", Double.class, ParameterMode.OUT);

        // Set input value
        query.setParameter("eno", empno);

        // Execute
        query.execute();

        // Collect results
        Map<String, Object> result = new HashMap<>();
        result.put("name", query.getOutputParameterValue("emp_name"));
        result.put("bonus", query.getOutputParameterValue("bonus"));
        return result;
    }
}
