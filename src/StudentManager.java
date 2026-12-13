import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class StudentManager
{
	private final List<Student> students = new ArrayList<>();
	private int nextId = 1;

	public Student registerStudent(String name)
	{
		if(name == null || name.isBlank())
		{
			throw new IllegalArgumentException(
				"Student name cannot be empty."
			);
		}

		Student s = new Student(nextId, name.trim());
		students.add(s);
		nextId++;

		return s;
	}

	public List<Student> getAllStudents()
	{
		return Collections.unmodifiableList(new ArrayList<>(students));
	}

	public Student findStudentById(int id)
	{
		for(Student student: students)
		{
			if(student.getId() == id)
			{
				return student;
			}
		}
		
		return null;
	}
}
