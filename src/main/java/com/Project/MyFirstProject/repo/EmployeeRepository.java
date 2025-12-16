package com.Project.MyFirstProject.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Project.MyFirstProject.model.EmployeeM;

@Repository
public interface EmployeeRepository extends JpaRepository<EmployeeM,Integer> {

}
