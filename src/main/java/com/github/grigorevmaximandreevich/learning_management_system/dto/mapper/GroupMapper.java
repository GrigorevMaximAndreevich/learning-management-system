package com.github.grigorevmaximandreevich.learning_management_system.dto.mapper;

import com.github.grigorevmaximandreevich.learning_management_system.dto.GroupDto;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Group;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface GroupMapper {

    @Mapping(target = "students", source = "students")
    GroupDto toDto(Group entity);

    @Mapping(target = "id", source = "id")
    @Mapping(target = "firstName", source = "firstName")
    @Mapping(target = "lastName", source = "lastName")
    GroupDto.StudentBriefDto toBriefDto(Student student);

    @Mapping(target = "students", ignore = true)
    Group toEntity(GroupDto dto);
}
