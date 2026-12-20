package com.github.grigorevmaximandreevich.learning_management_system.repository;

import com.github.grigorevmaximandreevich.learning_management_system.entity.Group;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GroupRepository extends JpaRepository<Group, Long> {

    @EntityGraph(value = "Group.students", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT g FROM Group g")
    List<Group> findAllWithStudents();

    @EntityGraph(value = "Group.students", type = EntityGraph.EntityGraphType.FETCH)
    @Query("SELECT g FROM Group g WHERE g.id = :id")
    Optional<Group> findByIdWithStudents(@Param("id") Long id);

    boolean existsByName(String name);
}
