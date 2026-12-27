package com.github.grigorevmaximandreevich.learning_management_system.dto.mapper;

import com.github.grigorevmaximandreevich.learning_management_system.dto.CourseDto;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(source = "teacher.id", target = "teacherId")
    @Mapping(source = "teacher.firstName", target = "teacherFirstName")
    @Mapping(source = "teacher.lastName", target = "teacherLastName")
    CourseDto toDto(Course entity);

    @Mapping(target = "teacher", ignore = true)
    Course toEntity(CourseDto dto);
}
