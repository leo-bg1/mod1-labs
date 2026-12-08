package reviewlab;

import java.util.HashMap;
import java.util.Map;

public class Course {
	String courseName;
	
	HashMap<Student, Integer> students;
	
	
	public Course (String courseName) {
		this.courseName = courseName;
		students = new HashMap<>();
	}
	
	public String getCourseName() {
		return courseName;
	}
	
	public void addStudent(Student student, int grade) {
		students.put(student, grade);
	}

	public void printStudentList() {
		for (Map.Entry<Student, Integer> entry : students.entrySet()) {
			Student student = entry.getKey();
			Integer grade = entry.getValue();
			
			System.out.println(student.getDetails() + " - Grade: " + grade);
			
		}
	}
	
}
