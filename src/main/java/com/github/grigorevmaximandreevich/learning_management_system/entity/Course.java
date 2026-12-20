package com.github.grigorevmaximandreevich.learning_management_system.entity;

import jakarta.persistence.*;
import lombok.*;

@NamedEntityGraph(
        name = "Course.teacher",
        attributeNodes = @NamedAttributeNode("teacher")
)
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Setter(AccessLevel.NONE)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "description", nullable = false)
    private String description;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "teacher_id", nullable = false)
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private Teacher teacher;

    public void setTeacher(Teacher teacher) {
        if (this.teacher != null) {
            this.teacher.getCourses().remove(this);
        }
        this.teacher = teacher;
        if (teacher != null) {
            teacher.getCourses().add(this);
        }
    }
}
