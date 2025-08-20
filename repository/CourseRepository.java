package student_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import student_management.Course;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {
}
