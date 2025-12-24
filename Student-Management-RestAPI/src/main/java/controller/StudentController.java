package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Student;

@RestController
@RequestMapping("/students")
public class StudentController {
	private List<Student> studentList =new ArrayList<>();
	
	@PostMapping
	public String addStudent(@RequestBody Student student) {
		studentList.add(student);
		return"Student added successfully";
	}
	
	@GetMapping
	public List<Student> getAllStudents(){
		return studentList;
	}
	
	@GetMapping("/{id}")
    public Object getStudentById(@PathVariable int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                return student;
            }
        }
        return "Student not found";
    }
	
	@PutMapping("/{id}")
	public Object updateStudent(@PathVariable int id,@RequestBody Student updatedStudent) {
		for(Student student : studentList) {
			if(student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setCourse(updatedStudent.getCourse());
                student.setDepartment(updatedStudent.getDepartment());
                student.setCollege(updatedStudent.getCollege());
                student.setCity(updatedStudent.getCity());
                student.setFees(updatedStudent.getFees());
                return "Student added successfully";
			}
		}
		return "Student not found";
	}
	
	@DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable int id) {
        for (Student student : studentList) {
            if (student.getId() == id) {
                studentList.remove(student);
                return "Student deleted successfully";
            }
        }
        return "Student not found";
    }

}

