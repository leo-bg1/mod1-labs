package reviewlab;

import java.util.ArrayList;

public class Program {

	public static void main(String[] args) {
		ArrayList<Course> courses = new ArrayList<>();
		Course english = new Course("English");
		Course maths =new Course("Maths");
		Course science =new Course("Science");
		
		courses.add(english);
		courses.add(maths);
		courses.add(science);
		
		Student student1 = new Student("Leo", "leo@example.com", "101");
		Student student2 = new Student("Ryan", "ryan@example.com", "102");
		Student student3 = new Student("Ben", "ben@example.com", "103");
		
		maths.addStudent(student1, 77);
		english.addStudent(student2, 67);
		science.addStudent(student3, 80);
		
		for (Course course : courses) {
			System.out.println("\nCourse: " + course.getCourseName());
			course.printStudentList();
		}
	
		
		
		
		
		

	}

}
