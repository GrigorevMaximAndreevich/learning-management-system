package com.github.grigorevmaximandreevich.learning_management_system.repository;

import com.github.grigorevmaximandreevich.learning_management_system.entity.Course;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    @EntityGraph(value = "Course.teacher", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT c FROM Course c")
    List<Course> findAllWithTeacher();

    @EntityGraph(value = "Course.teacher", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT c FROM Course c WHERE c.id = :id")
    Optional<Course> findByIdWithTeacher(@Param("id") Long id);

    @EntityGraph(value = "Course.teacher", type = EntityGraph.EntityGraphType.FETCH)
    List<Course> findByTeacherId(Long teacherId);
}

