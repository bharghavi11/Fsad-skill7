package com.example.courseapi.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.courseapi.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContaining(String title);
}