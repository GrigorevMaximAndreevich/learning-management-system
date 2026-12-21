package com.github.grigorevmaximandreevich.learning_management_system.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StudentDto {
    private Long id;
    private String firstName;
    private String lastName;
    private Set<GroupBriefDto> groups;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class GroupBriefDto {
        private Long id;
        private String name;
    }
}
