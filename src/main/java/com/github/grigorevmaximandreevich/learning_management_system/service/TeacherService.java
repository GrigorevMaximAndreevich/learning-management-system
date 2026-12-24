package com.github.grigorevmaximandreevich.learning_management_system.service;

import com.github.grigorevmaximandreevich.learning_management_system.dto.TeacherDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.mapper.TeacherMapper;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Teacher;
import com.github.grigorevmaximandreevich.learning_management_system.exception.EntityNotFoundException;
import com.github.grigorevmaximandreevich.learning_management_system.repository.TeacherRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    @Transactional(readOnly = true)
    public TeacherDto getTeacherById(Long id) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден учитель с id: " + id));

        return teacherMapper.toDto(teacher);
    }

    @Transactional(readOnly = true)
    public List<TeacherDto> getAllTeachers() {
        return teacherRepository.findAll().stream()
                .map(teacherMapper::toDto)
                .toList();
    }

    @Transactional
    public TeacherDto createTeacher(TeacherDto teacherDto) {
        Teacher teacher = teacherMapper.toEntity(teacherDto);
        Teacher savedTeacher = teacherRepository.save(teacher);

        return teacherMapper.toDto(savedTeacher);
    }

    @Transactional
    public TeacherDto updateTeacher(Long id, TeacherDto teacherDto) {
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден учитель с id: " + id));

        teacher.setFirstName(teacherDto.getFirstName());
        teacher.setLastName(teacherDto.getLastName());

        teacherRepository.save(teacher);
        return teacherMapper.toDto(teacher);
    }

    @Transactional
    public void deleteTeacher(Long id) {
        if (!teacherRepository.existsById(id)) {
            throw new EntityNotFoundException("Не найден учитель с id: " + id);
        }
        teacherRepository.deleteById(id);
    }
}
