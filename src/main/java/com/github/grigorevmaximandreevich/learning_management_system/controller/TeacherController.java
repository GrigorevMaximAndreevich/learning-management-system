package com.github.grigorevmaximandreevich.learning_management_system.controller;

import com.github.grigorevmaximandreevich.learning_management_system.dto.TeacherDto;
import com.github.grigorevmaximandreevich.learning_management_system.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
@Tag(name = "Teachers", description = "API для управления учителями")
public class TeacherController {

    private final TeacherService teacherService;

    @GetMapping("/{id}")
    @Operation(summary = "Получить данные об учителе по ID")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Учитель найден"),
            @ApiResponse(responseCode = "404", description = "Учитель не найден")
    })
    public TeacherDto getTeacherById(@PathVariable Long id) {
        return teacherService.getTeacherById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список всех учителей")
    public List<TeacherDto> getAllTeachers() {
        return teacherService.getAllTeachers();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать нового учителя")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Учитель успешно создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные")
    })
    public TeacherDto createTeacher(@Valid @RequestBody TeacherDto dto) {
        return teacherService.createTeacher(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить данные учитель")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Учитель успешно обновлен"),
            @ApiResponse(responseCode = "404", description = "Учитель не найден")
    })
    public TeacherDto updateTeacher(@PathVariable Long id, @Valid @RequestBody TeacherDto dto) {
        return teacherService.updateTeacher(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить данные об учителе")
    @ApiResponse(responseCode = "204", description = "Данные об учителе успешно удалены")
    public void deleteTeacher(@PathVariable Long id) {
        teacherService.deleteTeacher(id);
    }
}
