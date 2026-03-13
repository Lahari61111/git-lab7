package com.university.CourseManagement.repository;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.university.CourseManagement.entity.Course;

public interface CourseRepository extends JpaRepository<Course, Long> {

    List<Course> findByTitleContaining(String title);

}