import java.util.ArrayList;
import java.util.List;

public class StudentManager
{
	private List<Student> students;
	private int nextId = 1;

	StudentManager()
	{
		this.students = new ArrayList<>();
	}

	public Student registerStudent(String name)
	{
		Student s = new Student(nextId, name);
		this.students.add(s);
		nextId++;

		return s;
	}

	public List<Student> getAllStudents()
	{
		return this.students;
	}
}
