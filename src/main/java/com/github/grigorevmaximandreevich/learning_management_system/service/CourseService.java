package com.github.grigorevmaximandreevich.learning_management_system.service;

import com.github.grigorevmaximandreevich.learning_management_system.dto.CourseDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.mapper.CourseMapper;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Course;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Teacher;
import com.github.grigorevmaximandreevich.learning_management_system.exception.EntityNotFoundException;
import com.github.grigorevmaximandreevich.learning_management_system.repository.CourseRepository;
import com.github.grigorevmaximandreevich.learning_management_system.repository.TeacherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseService {

    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;
    private final CourseMapper courseMapper;

    @Transactional(readOnly = true)
    public CourseDto getCourseById(Long id) {
        Course course = courseRepository.findByIdWithTeacher(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден курс с id: " + id));

        return courseMapper.toDto(course);
    }

    @Transactional(readOnly = true)
    public List<CourseDto> getAllCourses() {
        return courseRepository.findAllWithTeacher().stream()
                .map(courseMapper::toDto)
                .toList();
    }

    @Transactional
    public CourseDto createCourse(CourseDto courseDto) {

        Teacher teacher = teacherRepository.findById(courseDto.getTeacherId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Не найден учитель с id: " + courseDto.getTeacherId()));

        Course course = courseMapper.toEntity(courseDto);
        course.setTeacher(teacher);

        Course savedCourse = courseRepository.save(course);

        return courseMapper.toDto(savedCourse);
    }

    @Transactional
    public CourseDto updateCourse(Long id, CourseDto dto) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найден курс с id: " + id));

        course.setName(dto.getName());
        course.setDescription(dto.getDescription());

        if (dto.getTeacherId() != null && !dto.getTeacherId().equals(course.getTeacher().getId())) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Не найден учитель с id: " + dto.getTeacherId()));
            course.setTeacher(teacher);
        }

        return courseMapper.toDto(course);
    }

    @Transactional
    public void deleteCourse(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new EntityNotFoundException("Course not found with id: " + id);
        }

        courseRepository.deleteById(id);
    }
}
