package com.github.grigorevmaximandreevich.learning_management_system.repository;

import com.github.grigorevmaximandreevich.learning_management_system.dto.filter.ScheduleFilter;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Schedule;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, Long>, JpaSpecificationExecutor<ScheduleFilter> {


    @Query("SELECT s FROM Schedule s " +
            "JOIN FETCH s.group " +
            "JOIN FETCH s.teacher " +
            "JOIN FETCH s.course")
    List<Schedule> findAllWithDetails();

    @Query("SELECT s FROM Schedule s " +
            "JOIN FETCH s.group " +
            "JOIN FETCH s.teacher " +
            "JOIN FETCH s.course " +
            "WHERE s.group.id = :groupId")
    Page<Schedule> findByGroupId(@Param("groupId") Long groupId, Pageable pageable);

    @Query("SELECT s FROM Schedule s " +
            "JOIN FETCH s.group " +
            "JOIN FETCH s.teacher " +
            "JOIN FETCH s.course " +
            "WHERE s.teacher.id = :teacherId")
    Page<Schedule> findByTeacherId(@Param("teacherId") Long teacherId, Pageable pageable);

    @Query("SELECT s FROM Schedule s " +
            "JOIN FETCH s.group " +
            "JOIN FETCH s.teacher " +
            "JOIN FETCH s.course " +
            "WHERE s.course.id = :courseId")
    List<Schedule> findByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT COUNT(s) > 0 FROM Schedule s " +
            "WHERE s.group.id = :groupId " +
            "AND s.startDate < :endDate " +
            "AND s.endDate > :startDate")
    boolean existsByGroupIdAndTimeOverlap(
            @Param("groupId") Long groupId,
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    @Modifying
    @Query("DELETE FROM Schedule s WHERE s.endDate < :cutoffDate")
    int deleteOlderThan(@Param("cutoffDate") LocalDateTime cutoffDate);
}
