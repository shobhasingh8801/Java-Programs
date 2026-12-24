package Programs;

public class Person {
	String name;
	char gender;
	String dob;
	Address a1;
	Person(String n, char g, String d){
		name = n;
		gender = g;
		dob = d;
	}
	void display() {
		System.out.println("Name = " +name);
		System.out.println("Gender = " +gender);
		System.out.println("dob = " +dob);
	}
	public static void main(String[] args) {
		Person p1 =new Person("Shobha", 'F', "08-08-2001");
		p1.display();
		Address a1 = new Address("Prasiddhi skills 2nd main", "BTM Stage 2","Bangalore",560076);
		a1.display();
	}
}
