class Person{
	private String name;
	private int age;
	
	public void setName(String name){
		this.name=name;
	}
	
	public void setAge(int age){
		this.age=age;
	}
	
	public void display(){
		System.out.println("name :"+name);
		System.out.println("Age :"+age);
	}
	
	
}


class Employee extends Person{
	
	
	private int empId;
	
	public void setEmployeeId(int empId){
		this.empId=empId;
	}
	
	public void display(){
		super.display();
		System.out.println("Employee ID :"+empId);
		}
	
	
}

class MethodOverriding{
	public static void main(String args[]){
		Employee e=new Employee();
		e.setName("Gokul");
		e.setAge(18);
		e.setEmployeeId(100);
		e.display();
	}
}