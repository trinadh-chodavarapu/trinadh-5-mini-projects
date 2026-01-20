package co.klu.student;

//This is not a spring program, just a setter class

public class Student {
	private int id;				//primitive
	private String name;		//primitive - Native to the current class
	private Address address;		//non-primitive - The one which is inherited from another class
	
	public void setId(int id) {this.id = id;}
	public void setName(String name) {this.name = name;}
	public void setAddress(Address address) {this.address = address;}
	
	@Override
	public String toString() {
		return "Student{id = " + id + ", name = '" + name + "', address = " + address + "}";
	}

}