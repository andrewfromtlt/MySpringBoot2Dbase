package ru.novikov.MySpringBoot2Dbase.service;
import ru.novikov.MySpringBoot2Dbase.entity.Student;
import java.util.List;

public interface StudentService {
    List<Student> getAllStudents();
    Student saveStudent(Student student);
    Student getStudent(int id);
    void deleteStudent(int id);
}
