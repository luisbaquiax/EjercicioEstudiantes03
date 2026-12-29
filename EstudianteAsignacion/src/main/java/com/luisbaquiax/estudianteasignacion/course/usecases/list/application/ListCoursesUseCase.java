package com.luisbaquiax.estudianteasignacion.course.usecases.list.application;

import com.luisbaquiax.estudianteasignacion.course.application.port.out.ICourseRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ListCoursesUseCase {

    private final ICourseRepository courses;

    @Transactional(readOnly = true)
    public List<ListCourseResult> execute() {
        return courses.findAll().stream()
                .map(course -> new ListCourseResult(
                        course.id(),
                        course.codigo(),
                        course.nombre(),
                        course.cupo()))
                .toList();
    }
}
