package com.luisbaquiax.estudianteasignacion.course.application.service.list;

import com.luisbaquiax.estudianteasignacion.course.application.port.in.list.ListCourseResult;
import com.luisbaquiax.estudianteasignacion.course.application.port.in.list.ListCoursesUseCase;
import com.luisbaquiax.estudianteasignacion.course.application.port.out.CourseRepository;

import java.util.List;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ListCoursesService implements ListCoursesUseCase {
    private final CourseRepository repository;

    @Override
    @Transactional(readOnly = true)
    public List<ListCourseResult> execute() {
        return repository.findAll().stream()
                .map(course -> new ListCourseResult(
                        course.id(),
                        course.codigo(),
                        course.nombre(),
                        course.cupo()))
                .toList();
    }
}
