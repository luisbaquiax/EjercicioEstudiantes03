package com.luisbaquiax.estudianteasignacion.course.infrastructure.adapter.out.persistence;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.repository.query.Param;
import jakarta.persistence.LockModeType;

public interface CourseJpaRepository extends JpaRepository<CourseEntity, Long> {
    boolean existsByCodigo(String codigo);

    Optional<CourseEntity> findByCodigo(String codigo);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from CourseEntity c where c.id = :id")
    Optional<CourseEntity> findByIdForUpdate(@Param("id") Long id);

    @Modifying
    @Query(
            "update CourseEntity course "
                    + "set course.lugaresDisponibles = course.lugaresDisponibles - 1 "
                    + "where course.id = :id and course.lugaresDisponibles > 0"
    )
    int decrementAvailable(@Param("id") Long id);
}
