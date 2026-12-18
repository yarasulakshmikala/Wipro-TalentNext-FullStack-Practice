
package student_management.service;

import student_management.dto.StudentDTO;
import student_management.model.Student;
import student_management.repository.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

@Service
public class StudentService {

    private static final Logger logger =
            LoggerFactory.getLogger(StudentService.class);

    @Autowired
    private StudentRepository studentRepository;

    // Convert Entity to DTO
    private StudentDTO convertToDTO(Student student) {
        return new StudentDTO(
                student.getStudentName(),
                student.getDepartment(),
                student.getEmail(),
                (float) student.getMarks()
        );
    }

    // Get all students
    public List<StudentDTO> getAllStudents() {
        logger.info("Fetching all students");

        return studentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // Get student by ID
    public StudentDTO getStudentById(Long id) {
        logger.info("Fetching student with ID: {}", id);

        return studentRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    // Add student
    public StudentDTO addStudent(StudentDTO dto) {
        logger.info("Adding new student: {}", dto.getStudentName());

        Student student = new Student();

        student.setStudentName(dto.getStudentName());
        student.setDepartment(dto.getDepartment());
        student.setEmail(dto.getEmail());
        student.setMarks(dto.getMarks());

        Student savedStudent = studentRepository.save(student);

        logger.info("Student created successfully with ID: {}",
                savedStudent.getStudentId());

        return convertToDTO(savedStudent);
    }

    // Update student
    public StudentDTO updateStudent(Long id, StudentDTO dto) {
        logger.info("Updating student with ID: {}", id);

        Student student = studentRepository.findById(id)
                .orElse(null);

        if (student == null) {
            logger.warn("Student not found with ID: {}", id);
            return null;
        }

        student.setStudentName(dto.getStudentName());
        student.setDepartment(dto.getDepartment());
        student.setEmail(dto.getEmail());
        student.setMarks(dto.getMarks());

        Student updatedStudent = studentRepository.save(student);

        logger.info("Student updated successfully with ID: {}", id);

        return convertToDTO(updatedStudent);
    }

    // Delete student
    public boolean deleteStudent(Long id) {
        logger.info("Deleting student with ID: {}", id);

        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);

            logger.info("Student deleted successfully with ID: {}", id);

            return true;
        }

        logger.warn("Student not found for deletion with ID: {}", id);
        return false;
    }
}
