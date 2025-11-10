package com.Basic.CurdOperations.Repository;

import com.Basic.CurdOperations.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student , Long>{

}
