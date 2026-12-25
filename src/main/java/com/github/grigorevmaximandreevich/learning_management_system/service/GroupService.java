package com.github.grigorevmaximandreevich.learning_management_system.service;

import com.github.grigorevmaximandreevich.learning_management_system.dto.GroupDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.mapper.GroupMapper;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Group;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Student;
import com.github.grigorevmaximandreevich.learning_management_system.exception.EntityNotFoundException;
import com.github.grigorevmaximandreevich.learning_management_system.exception.ValidationException;
import com.github.grigorevmaximandreevich.learning_management_system.repository.GroupRepository;
import com.github.grigorevmaximandreevich.learning_management_system.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class GroupService {

    private final GroupRepository groupRepository;
    private final StudentRepository studentRepository;
    private final GroupMapper groupMapper;

    @Transactional(readOnly = true)
    public GroupDto getGroupById(Long id) {

        Group group = groupRepository.findByIdWithStudents(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + id));

        return groupMapper.toDto(group);
    }

    @Transactional(readOnly = true)
    public List<GroupDto> getAllGroups() {
        return groupRepository.findAllWithStudents().stream()
                .map(groupMapper::toDto)
                .toList();
    }

    @Transactional
    public GroupDto createGroup(GroupDto dto) {

        if (groupRepository.existsByName(dto.getName())) {
            throw new ValidationException("Группа с именем '" + dto.getName() + "' уже существует");
        }

        Group group = groupMapper.toEntity(dto);

        if (dto.getStudents() != null && !dto.getStudents().isEmpty()) {
            Set<Student> students = new HashSet<>();
            for (GroupDto.StudentBriefDto studentDto : dto.getStudents()) {
                Student student = studentRepository.findById(studentDto.getId())
                        .orElseThrow(() -> new EntityNotFoundException(
                                "Не найден студент с id: " + studentDto.getId()));
                students.add(student);
            }
            group.setStudents(students);
        }

        Group saved = groupRepository.save(group);

        return groupMapper.toDto(saved);
    }

    @Transactional
    public GroupDto updateGroup(Long id, GroupDto dto) {

        Group group = groupRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + id));

        group.setName(dto.getName());

        return groupMapper.toDto(group);
    }

    @Transactional
    public GroupDto addStudentToGroup(Long groupId, Long studentId) {

        Group group = groupRepository.findByIdWithStudents(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + groupId));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + studentId));

        group.addStudent(student);

        return groupMapper.toDto(group);
    }

    @Transactional
    public GroupDto removeStudentFromGroup(Long groupId, Long studentId) {

        Group group = groupRepository.findByIdWithStudents(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + groupId));

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + studentId));

        group.removeStudent(student);

        return groupMapper.toDto(group);
    }

    @Transactional
    public void deleteGroup(Long id) {
        if (!groupRepository.existsById(id)) {
            throw new EntityNotFoundException("Group not found with id: " + id);
        }

        groupRepository.deleteById(id);
    }
}
