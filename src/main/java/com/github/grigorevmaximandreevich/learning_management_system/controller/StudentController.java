package com.github.grigorevmaximandreevich.learning_management_system.controller;

import com.github.grigorevmaximandreevich.learning_management_system.dto.StudentDto;
import com.github.grigorevmaximandreevich.learning_management_system.service.StudentService;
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
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Students", description = "API для управления студентами")
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/{id}")
    @Operation(summary = "Получить студента по ID со списком его групп")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент найден"),
            @ApiResponse(responseCode = "404", description = "Студент не найден")
    })
    public StudentDto getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список всех студентов")
    public List<StudentDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать нового студента (обязательно указать минимум одну группу)")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Студент успешно создан"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные")
    })
    public StudentDto createStudent(@Valid @RequestBody StudentDto dto) {
        return studentService.createStudent(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить имя/фамилию студента")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент успешно обновлен"),
            @ApiResponse(responseCode = "404", description = "Студент не найден")
    })
    public StudentDto updateStudent(@PathVariable Long id, @Valid @RequestBody StudentDto dto) {
        return studentService.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить студента")
    @ApiResponse(responseCode = "204", description = "Данные о студенте успешно удалены")
    public void deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
    }

    @PostMapping("/{studentId}/groups/{groupId}")
    @Operation(summary = "Добавить студента в группу")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент добавлен в группу"),
            @ApiResponse(responseCode = "404", description = "Студент или группа не найдены")
    })
    public StudentDto addStudentToGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        return studentService.addStudentToGroup(studentId, groupId);
    }

    @DeleteMapping("/{studentId}/groups/{groupId}")
    @Operation(summary = "Удалить студента из группы")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент удален из группы"),
            @ApiResponse(responseCode = "404", description = "Студент или группа не найдены")
    })
    public StudentDto removeStudentFromGroup(@PathVariable Long studentId, @PathVariable Long groupId) {
        return studentService.removeStudentFromGroup(studentId, groupId);
    }
}

