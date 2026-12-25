package com.github.grigorevmaximandreevich.learning_management_system.service;

import com.github.grigorevmaximandreevich.learning_management_system.dto.ScheduleDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.filter.ScheduleFilter;
import com.github.grigorevmaximandreevich.learning_management_system.dto.mapper.ScheduleMapper;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Course;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Group;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Schedule;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Teacher;
import com.github.grigorevmaximandreevich.learning_management_system.exception.EntityNotFoundException;
import com.github.grigorevmaximandreevich.learning_management_system.exception.ScheduleConflictException;
import com.github.grigorevmaximandreevich.learning_management_system.repository.CourseRepository;
import com.github.grigorevmaximandreevich.learning_management_system.repository.GroupRepository;
import com.github.grigorevmaximandreevich.learning_management_system.repository.ScheduleRepository;
import com.github.grigorevmaximandreevich.learning_management_system.repository.TeacherRepository;
import com.github.grigorevmaximandreevich.learning_management_system.specification.ScheduleSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class ScheduleService {

    private final ScheduleRepository scheduleRepository;
    private final GroupRepository groupRepository;
    private final TeacherRepository teacherRepository;
    private final CourseRepository courseRepository;
    private final ScheduleMapper scheduleMapper;

    @Transactional(readOnly = true)
    public ScheduleDto getScheduleById(Long id) {
        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найдено расписание с id: " + id));

        return scheduleMapper.toDto(schedule);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> searchSchedules(ScheduleFilter filter, Pageable pageable) {

        Specification<Schedule> spec = ScheduleSpecifications.byFilter(filter);
        Page<Schedule> schedules = scheduleRepository.findAllByFilter(spec, pageable);

        return schedules.map(scheduleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> getSchedulesByGroup(Long groupId, Pageable pageable) {
        return scheduleRepository.findByGroupId(groupId, pageable)
                .map(scheduleMapper::toDto);
    }

    @Transactional(readOnly = true)
    public Page<ScheduleDto> getSchedulesByTeacher(Long teacherId, Pageable pageable) {
        return scheduleRepository.findByTeacherId(teacherId, pageable)
                .map(scheduleMapper::toDto);
    }

    @Transactional
    public ScheduleDto createSchedule(ScheduleDto dto) {

        if (scheduleRepository.existsByGroupIdAndTimeOverlap(
                dto.getGroupId(), dto.getStartDate(), dto.getEndDate())) {
            throw new ScheduleConflictException(
                    "Группа уже занята в этот период времени");
        }

        Group group = groupRepository.findById(dto.getGroupId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Не найдена группа с id: " + dto.getGroupId()));

        Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Не найден учитель id: " + dto.getTeacherId()));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "Не найден курс id: " + dto.getCourseId()));

        Schedule schedule = scheduleMapper.toEntity(dto);
        schedule.setGroup(group);
        schedule.setTeacher(teacher);
        schedule.setCourse(course);

        Schedule saved = scheduleRepository.save(schedule);

        return scheduleMapper.toDto(saved);
    }

    @Transactional
    public ScheduleDto updateSchedule(Long id, ScheduleDto dto) {

        Schedule schedule = scheduleRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Не найдено расписание с id: " + id));

        if (scheduleRepository.existsByGroupIdAndTimeOverlap(
                dto.getGroupId(), dto.getStartDate(), dto.getEndDate())) {
            throw new ScheduleConflictException(
                    "Группа уже занята в этот период времени");
        }

        schedule.setStartDate(dto.getStartDate());
        schedule.setEndDate(dto.getEndDate());

        if (!schedule.getGroup().getId().equals(dto.getGroupId())) {
            Group group = groupRepository.findById(dto.getGroupId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Не найдена группа с id: " + dto.getGroupId()));
            schedule.setGroup(group);
        }

        if (!schedule.getTeacher().getId().equals(dto.getTeacherId())) {
            Teacher teacher = teacherRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Не найден учитель с id: " + dto.getTeacherId()));
            schedule.setTeacher(teacher);
        }

        if (!schedule.getCourse().getId().equals(dto.getCourseId())) {
            Course course = courseRepository.findById(dto.getCourseId())
                    .orElseThrow(() -> new EntityNotFoundException(
                            "Не найден курс id: " + dto.getCourseId()));
            schedule.setCourse(course);
        }

        return scheduleMapper.toDto(schedule);
    }

    @Transactional
    public void deleteSchedule(Long id) {
        if (!scheduleRepository.existsById(id)) {
            throw new EntityNotFoundException("Не найдено расписание с id: " + id);
        }

        scheduleRepository.deleteById(id);
    }

    @Scheduled(cron = "0 0 0 * * ?")
    @Transactional
    public void deleteOldSchedules() {
        LocalDateTime oneYearAgo = LocalDateTime.now().minusYears(1);
        int deleted = scheduleRepository.deleteOlderThan(oneYearAgo);
    }
}
