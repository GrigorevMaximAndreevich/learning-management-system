package com.github.grigorevmaximandreevich.learning_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ScheduleDto {
    private Long id;
    private LocalDateTime startDate;
    private LocalDateTime endDate;

    private Long groupId;
    private String groupName;

    private Long teacherId;
    private String teacherFirstName;
    private String teacherLastName;

    private Long courseId;
    private String courseName;
    private String courseDescription;
}
