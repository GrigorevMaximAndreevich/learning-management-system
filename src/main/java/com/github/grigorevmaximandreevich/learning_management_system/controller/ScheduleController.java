package com.github.grigorevmaximandreevich.learning_management_system.controller;

import com.github.grigorevmaximandreevich.learning_management_system.dto.ScheduleDto;
import com.github.grigorevmaximandreevich.learning_management_system.dto.filter.ScheduleFilter;
import com.github.grigorevmaximandreevich.learning_management_system.service.ScheduleService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/schedules")
@RequiredArgsConstructor
@Tag(name = "Schedules", description = "API для управления расписанием занятий")
public class ScheduleController {

    private final ScheduleService scheduleService;

    @GetMapping("/{id}")
    @Operation(summary = "Получить информацию о конкретном занятии")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Занятие найдено"),
            @ApiResponse(responseCode = "404", description = "Занятие не найдено")
    })
    public ScheduleDto getScheduleById(@PathVariable Long id) {
        return scheduleService.getScheduleById(id);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить занятие из расписания")
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Занятие успешно удалено"),
            @ApiResponse(responseCode = "404", description = "Занятие не найдено")
    })
    public void deleteSchedule(@PathVariable Long id) {
        scheduleService.deleteSchedule(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать новое занятие в расписании")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Занятие успешно создано"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные (например, дата окончания раньше даты начала)"),
            @ApiResponse(responseCode = "404", description = "Группа, преподаватель или курс не найдены"),
            @ApiResponse(responseCode = "409", description = "Конфликт расписания: группа уже занята в указанный временной промежуток")
    })
    public ScheduleDto createSchedule(@Valid @RequestBody ScheduleDto dto) {
        return scheduleService.createSchedule(dto);
    }

    @GetMapping("/group/{groupId}")
    @Operation(summary = "Просмотреть график проведения курсов для определенной группы")
    @ApiResponse(responseCode = "200", description = "График успешно получен")
    public Page<ScheduleDto> getSchedulesByGroup(
            @PathVariable Long groupId,
            @Parameter(description = "Параметры пагинации (page, size, sort)")
            @PageableDefault(page = 0, size = 10) Pageable pageable) {

        return scheduleService.getSchedulesByGroup(groupId, pageable);
    }

    @GetMapping("/teacher/{teacherId}")
    @Operation(summary = "Просмотреть график занятий для определенного преподавателя")
    @ApiResponse(responseCode = "200", description = "График успешно получен")
    public Page<ScheduleDto> getSchedulesByTeacher(
            @PathVariable Long teacherId,
            @Parameter(description = "Параметры пагинации (page, size, sort)")
            @PageableDefault(page = 0, size = 10) Pageable pageable) {

        return scheduleService.getSchedulesByTeacher(teacherId, pageable);
    }

    @GetMapping("/search")
    @Operation(summary = "Поиск расписания с динамической фильтрацией")
    @ApiResponse(responseCode = "200", description = "Результаты поиска успешно получены")
    public Page<ScheduleDto> searchSchedules(
            @ModelAttribute ScheduleFilter filter,
            @PageableDefault(page = 0, size = 10) Pageable pageable) {

        return scheduleService.searchSchedules(filter, pageable);
    }
}
