package com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.repositories;

import com.luisbaquiax.estudianteasignacion.course.infrastructure.persistence.entities.CourseJpaEntity;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CourseJpaRepository extends JpaRepository<CourseJpaEntity, Long> {

    boolean existsByCodigo(String codigo);

    Optional<CourseJpaEntity> findByCodigo(String codigo);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select c from CourseJpaEntity c where c.id = :id")
    Optional<CourseJpaEntity> findByIdForUpdate(@Param("id") Long id);

    @Modifying
    @Query(
            "update CourseJpaEntity course "
                    + "set course.lugaresDisponibles = course.lugaresDisponibles - 1 "
                    + "where course.id = :id and course.lugaresDisponibles > 0"
    )
    int decrementAvailable(@Param("id") Long id);
}
