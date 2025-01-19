package in.ashokeit.repository;

import java.io.Serializable;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ashokeit.binding.Student;

public interface StudentReposetory extends JpaRepository<Student,Serializable>{

}
