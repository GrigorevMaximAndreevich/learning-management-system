package com.github.grigorevmaximandreevich.learning_management_system.service;

import com.github.grigorevmaximandreevich.learning_management_system.dto.StudentDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.mapper.StudentMapper;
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
public class StudentService {

    private final StudentRepository studentRepository;
    private final GroupRepository groupRepository;
    private final StudentMapper studentMapper;

    @Transactional(readOnly = true)
    public StudentDto getStudentById(Long id) {

        Student student = studentRepository.findByIdWithGroups(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + id));

        return studentMapper.toDto(student);
    }

    @Transactional(readOnly = true)
    public List<StudentDto> getAllStudents() {

        return studentRepository.findAllWithGroups().stream()
                .map(studentMapper::toDto)
                .toList();
    }

    @Transactional
    public StudentDto createStudent(StudentDto dto) {

        if (dto.getGroups() == null || dto.getGroups().isEmpty()) {
            throw new ValidationException("Студент должен состоять хотя бы в 1 группе");
        }

        Student student = studentMapper.toEntity(dto);

        Set<Group> groups = new HashSet<>();
        for (StudentDto.GroupBriefDto groupDto : dto.getGroups()) {
            Group group = groupRepository.findById(groupDto.getId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Не найдена группа с id: " + groupDto.getId()));
            groups.add(group);
        }
        student.setGroups(groups);

        Student saved = studentRepository.save(student);

        return studentMapper.toDto(saved);
    }

    @Transactional
    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + id));

        student.setFirstName(dto.getFirstName());
        student.setLastName(dto.getLastName());

        return studentMapper.toDto(student);
    }

    @Transactional
    public StudentDto addStudentToGroup(Long studentId, Long groupId) {

        Student student = studentRepository.findByIdWithGroups(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + studentId));

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + groupId));

        student.addGroup(group);

        return studentMapper.toDto(student);
    }

    @Transactional
    public StudentDto removeStudentFromGroup(Long studentId, Long groupId) {

        Student student = studentRepository.findByIdWithGroups(studentId)
                .orElseThrow(() -> new EntityNotFoundException("Не найден студент с id: " + studentId));

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new EntityNotFoundException("Не найдена группа с id: " + groupId));

        if (student.getGroups().size() <= 1) {
            throw new ValidationException("Студент должен состоять хотя бы в 1 группе");
        }

        student.removeGroup(group);

        return studentMapper.toDto(student);
    }

    @Transactional
    public void deleteStudent(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new EntityNotFoundException("Не найден студент с id: " + id);
        }

        studentRepository.deleteById(id);
    }

}
