package com.springBoot.Spring.Mvc.Project.repository;

import com.springBoot.Spring.Mvc.Project.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {
}
