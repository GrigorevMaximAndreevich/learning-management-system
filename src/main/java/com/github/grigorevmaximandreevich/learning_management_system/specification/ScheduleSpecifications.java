package com.github.grigorevmaximandreevich.learning_management_system.specification;

import com.github.grigorevmaximandreevich.learning_management_system.dto.filter.ScheduleFilter;
import com.github.grigorevmaximandreevich.learning_management_system.entity.Schedule;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.util.ArrayList;
import java.util.List;


public class ScheduleSpecifications {

    public static Specification<Schedule> byFilter(ScheduleFilter filter) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filter.getGroupId() != null) {
                predicates.add(cb.equal(root.get("group").get("id"), filter.getGroupId()));
            }

            if (filter.getTeacherId() != null) {
                predicates.add(cb.equal(root.get("teacher").get("id"), filter.getTeacherId()));
            }

            if (filter.getCourseId() != null) {
                predicates.add(cb.equal(root.get("course").get("id"), filter.getCourseId()));
            }

            if (filter.getStartDateFrom() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("startDate"), filter.getStartDateFrom()));
            }
            if (filter.getStartDateTo() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("startDate"), filter.getStartDateTo()));
            }

            if (filter.getEndDateFrom() != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("endDate"), filter.getEndDateFrom()));
            }
            if (filter.getEndDateTo() != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("endDate"), filter.getEndDateTo()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
