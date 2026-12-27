package com.github.grigorevmaximandreevich.learning_management_system.controller;

import com.github.grigorevmaximandreevich.learning_management_system.dto.GroupDto;
import com.github.grigorevmaximandreevich.learning_management_system.service.GroupService;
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
@RequestMapping("/api/groups")
@RequiredArgsConstructor
@Tag(name = "Groups", description = "API для управления группами")
public class GroupController {

    private final GroupService groupService;

    @GetMapping("/{id}")
    @Operation(summary = "Получить группу по ID со списком студентов")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Группа найдена"),
            @ApiResponse(responseCode = "404", description = "Группа не найдена")
    })
    public GroupDto getGroupById(@PathVariable Long id) {
        return groupService.getGroupById(id);
    }

    @GetMapping
    @Operation(summary = "Получить список всех групп")
    public List<GroupDto> getAllGroups() {
        return groupService.getAllGroups();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Создать новую группу")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Группа успешно создана"),
            @ApiResponse(responseCode = "400", description = "Некорректные данные или название уже существует")
    })
    public GroupDto createGroup(@Valid @RequestBody GroupDto dto) {
        return groupService.createGroup(dto);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить название группы")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Группа успешно обновлена"),
            @ApiResponse(responseCode = "404", description = "Группа не найдена")
    })
    public GroupDto updateGroup(@PathVariable Long id, @Valid @RequestBody GroupDto dto) {
        return groupService.updateGroup(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Удалить группу")
    @ApiResponse(responseCode = "204", description = "Группа успешно удалена")
    public void deleteGroup(@PathVariable Long id) {
        groupService.deleteGroup(id);
    }

    @PostMapping("/{groupId}/students/{studentId}")
    @Operation(summary = "Добавить студента в группу")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент добавлен в группу"),
            @ApiResponse(responseCode = "404", description = "Группа или студент не найдены")
    })
    public GroupDto addStudentToGroup(@PathVariable Long groupId, @PathVariable Long studentId) {
        return groupService.addStudentToGroup(groupId, studentId);
    }

    @DeleteMapping("/{groupId}/students/{studentId}")
    @Operation(summary = "Удалить студента из группы")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Студент удален из группы"),
            @ApiResponse(responseCode = "404", description = "Группа или студент не найдены")
    })
    public GroupDto removeStudentFromGroup(@PathVariable Long groupId, @PathVariable Long studentId) {
        return groupService.removeStudentFromGroup(groupId, studentId);
    }
}
