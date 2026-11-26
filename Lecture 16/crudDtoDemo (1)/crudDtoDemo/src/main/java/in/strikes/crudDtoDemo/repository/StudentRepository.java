package in.strikes.crudDtoDemo.repository;

import in.strikes.crudDtoDemo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

public class StudentRepository extends JpaRepository<Student,Long> {

}
