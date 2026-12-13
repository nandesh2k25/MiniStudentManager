public class Student{
	private final int id;
	private final String name;
	
	Student(int id, String name)
	{
		this.id = id;
		this.name = name;
	}
	
	public int getId()
	{
		return this.id;
	}

	public String getName()
	{
		return this.name;
	}

	@Override
	public String toString(){
		return "ID: " + id + " | Name: " + name;
	}
}
