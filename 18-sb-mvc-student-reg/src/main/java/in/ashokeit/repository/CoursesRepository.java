package in.ashokeit.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import in.ashokeit.entity.Courses;

@Repository
public interface CoursesRepository extends JpaRepository<Courses, Serializable>{

}
