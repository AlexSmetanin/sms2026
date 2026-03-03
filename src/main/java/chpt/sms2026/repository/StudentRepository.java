package chpt.sms2026.repository;

import chpt.sms2026.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface  StudentRepository extends JpaRepository<Student, Long> {
}
