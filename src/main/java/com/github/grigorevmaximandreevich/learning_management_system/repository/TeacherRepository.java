package com.github.grigorevmaximandreevich.learning_management_system.repository;

import com.github.grigorevmaximandreevich.learning_management_system.entity.Teacher;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    @EntityGraph(value = "Teacher.courses", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT t FROM Teacher t")
    List<Teacher> findAllWithCourses();

    @EntityGraph(value = "Teacher.courses", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT t FROM Teacher t WHERE t.id = :id")
    Optional<Teacher> findByIdWithCourses(@Param("id") Long id);
}
