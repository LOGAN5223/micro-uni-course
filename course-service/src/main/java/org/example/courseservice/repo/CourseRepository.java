package org.example.courseservice.repo;

import org.example.courseservice.dao.CourseDAO;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<CourseDAO, Long> {
    List<CourseDAO> findAllByUuid(String uuid);
}
