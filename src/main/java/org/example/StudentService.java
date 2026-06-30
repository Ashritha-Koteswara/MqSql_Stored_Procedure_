package org.example;
import java.util.List;

public class StudentService {

    private final StudentRepository repository = new StudentRepository();


    public void addStudent(Student student) throws Exception {
        repository.addStudent(student);
    }


    public List<Student> getAllStudents() throws Exception {
        return repository.getAllStudents();
    }


    public Student getStudentById(int id) throws Exception {

        Student student = repository.getStudentById(id);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student with id " + id + " not found");
        }

        return student;
    }


    public void updateStudent(int id, Student updatedStudent)
            throws Exception {

        boolean updated =
                repository.updateStudent(id, updatedStudent);

        if (!updated) {
            throw new StudentNotFoundException(
                    "Student with id " + id + " not found");
        }
    }


    public void deleteStudent(int id)
            throws Exception {

        boolean deleted =
                repository.deleteStudent(id);

        if (!deleted) {
            throw new StudentNotFoundException(
                    "Student with id " + id + " not found");
        }
    }
}