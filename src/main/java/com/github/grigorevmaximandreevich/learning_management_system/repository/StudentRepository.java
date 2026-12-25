package com.github.grigorevmaximandreevich.learning_management_system.repository;

import com.github.grigorevmaximandreevich.learning_management_system.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    @EntityGraph(value = "Student.groups", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT s FROM Student s")
    List<Student> findAllWithGroups();

    @EntityGraph(value = "Student.groups", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT s FROM Student s WHERE s.id = :id")
    Optional<Student> findByIdWithGroups(@Param("id") Long id);
}
