package com.github.grigorevmaximandreevich.learning_management_system.dto.mapper;

import com.github.grigorevmaximandreevich.learning_management_system.dto.TeacherDto;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Teacher;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TeacherMapper {
    TeacherDto toDto(Teacher entity);
    Teacher toEntity(TeacherDto dto);
    void updateEntityFromDto(TeacherDto dto, Teacher entity);
}
