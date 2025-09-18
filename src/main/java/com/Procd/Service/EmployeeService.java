package com.Procd.Service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Procd.Repository.EmployeeRepository;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    public Map<String, Object> getBonus(Integer empno) {
        return repo.calculateBonus(empno);
    }
}
