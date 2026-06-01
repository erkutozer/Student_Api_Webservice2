import java.util.ArrayList;
import java.util.List;

public class StudentRepository {

	
	List<Student> students = new ArrayList<Student>();
	
	
	public List<Student> getAllStudents(){
		return students;
	}
	
	public Student getStudentById(int id) {
		
		for(Student s: students) {
			if(s.getId() == id) {
				return s;
			}
		}
		return null;
		
	}
	
	public void addStudents(Student student) {
		
		students.add(student);
		
	}
	
	public void deleteStudents(int id) {
		
		students.removeIf(student-> student.getId() == id);
	}
	
}
