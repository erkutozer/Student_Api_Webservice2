import java.util.List;


public class StudentService {

	private StudentRepository studentRepository;
	
	public StudentService() {
		
		studentRepository = new StudentRepository();
				
	}
	
	public List<Student> getAllStudents() {
		return studentRepository.getAllStudents();
	}
	
	
	public String addStudents(Student student) {
		if(student == null) {
			return "Lütfen bir öğrenci giriniz.";
		}
		
		Student existingStudent = studentRepository.getStudentById(student.getId());
		
		if(existingStudent != null) {
			return "Böyle bir öğrenci zaten var.";
		}
		
		if(student.getAge() < 0 || student.getAge() > 100) {
			return "Öğrencinin yaşı 0'dan küçük veya 100'den büyük olamaz.";
		}
		
		if(student.getName() == null || student.getName().isEmpty()) {
			return "Öğrencinin bir ismi olmalı.";
		}
		
		studentRepository.addStudents(student);
		return null;
	}
	
	public String deleteStudents(int id) {
		Student student = studentRepository.getStudentById(id);
		
		if(student != null) {
			studentRepository.deleteStudents(id);
			return null;
		}
		else {
			return "Böyle id'li bir öğrenci yok.";
		}
	}
	
}
