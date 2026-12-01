package fileio;

public class student {
	private int id;
	private String name;
	private String gender;
	
	public student(int id, String name, String gender) {
		this.id = id;
		this.name = name;
		this.gender = gender;
	}
	public int getID() {
		return id;
	}
	public String getName() {
		return name;
	}
	public String getGender() {
		return gender;
	}
}