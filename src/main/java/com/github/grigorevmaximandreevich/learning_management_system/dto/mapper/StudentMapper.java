package com.github.grigorevmaximandreevich.learning_management_system.dto.mapper;

import com.github.grigorevmaximandreevich.learning_management_system.dto.StudentDto;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Group;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "groups", source = "groups")
    StudentDto toDto(Student entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    StudentDto.GroupBriefDto toBriefDto(Group group);

    @Mapping(target = "groups", ignore = true)
    Student toEntity(StudentDto dto);
}
