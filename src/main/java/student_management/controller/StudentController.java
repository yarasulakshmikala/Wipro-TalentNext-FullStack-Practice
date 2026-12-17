
package student_management.controller;

import student_management.model.Student;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private List<Student> students = new ArrayList<>();
    private Long nextId = 1L;

    // 1. GET - Retrieve all students
    @GetMapping
    public List<Student> getAllStudents() {
        return students;
    }

    // 2. GET - Retrieve student by ID
    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id) {

        return students.stream()
                .filter(student -> student.getStudentId().equals(id))
                .findFirst()
                .orElse(null);
    }

    // 3. POST - Add new student
    @PostMapping
    public Student addStudent(@RequestBody Student student) {

        student.setStudentId(nextId++);
        students.add(student);

        return student;
    }

    // 4. PUT - Update student
    @PutMapping("/{id}")
    public Student updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent) {

        for (Student student : students) {

            if (student.getStudentId().equals(id)) {

                student.setStudentName(updatedStudent.getStudentName());
                student.setDepartment(updatedStudent.getDepartment());
                student.setEmail(updatedStudent.getEmail());
                student.setMarks(updatedStudent.getMarks());

                return student;
            }
        }

        return null;
    }

    // 5. DELETE - Delete student
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {

        boolean removed = students.removeIf(
                student -> student.getStudentId().equals(id)
        );

        if (removed) {
            return "Student deleted successfully";
        }

        return "Student not found";
    }
}
