package co.klu.student;

//This is not a spring program, just a setter class

public class Address {
	private String city;
	private String state;
	
	public void setCity(String city) {this.city = city;}
	public void setState(String state) {this.state = state;}
	
	@Override
	public String toString() {
		return "Address{city = '" + city + "', state = '" + state + "'}";
	}

}