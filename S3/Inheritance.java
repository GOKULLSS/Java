class Employee{
	private String name;
	private int age;
	private String address;
	private int salary;
	public void printSalary(){
		System.out.println("(printSalary)Salary :"+salary);
	}
	public void setName(String name){
		this.name=name;
	}
	public String getName(){
		return name;
	}
	public void setAddress(String address){
		this.address=address;
	}
	public String getAddress(){
		return address;
	}
	public void setAge(int age){
		this.age=age;
	}
	public int getAge(){
		return age;
	}
	public void setSalary(int salary){
		this.salary=salary;
	}
	public int getSalary(){
		return salary;
	}
}

class Officer extends Employee{
	          private String specialisation;
			  public void setSpecialisation(String specialisation){
				  this.specialisation=specialisation;
			  }
			  public String getSpecialisation(){
				  return specialisation;
			  }
}

class Manager extends Employee{
              
			  private String dipartment;
			  public void setDipartment(String dipartment){
				  this.dipartment=dipartment;
			  }
			  public String getDipartment(){
				  return dipartment;
			  }
}

class Inheritance{
	     public static void main(String args[]){
			 
			 
			   Officer o=new Officer();
			   o.setName("Gokul");
			   o.setAge(18);
			   o.setAddress("Thiruvananthapuram");
			   o.setSalary(100000);
			   o.setSpecialisation("Software Engineer");
			   
			   
			   Manager m=new Manager();
			   m.setName("Gokul");
			   m.setAge(18);
			   m.setAddress("Thiruvananthapuram");
			   m.setSalary(100000);
			   m.setDipartment("Game");
			   
			   
			   System.out.println("Officer Details");
			   System.out.println("Name : "+o.getName());
			   System.out.println("Age : "+o.getAge());
			   System.out.println("Address :"+o.getAddress());
			   System.out.println("(getSalary)Salary  :"+o.getSalary());
			   o.printSalary();
			   System.out.println("Specialisation:"+o.getSpecialisation());
			   
			   
			   System.out.println("Manager Details ");
			   System.out.println("Name : "+m.getName());
			   System.out.println("Age : "+m.getAge());
			   System.out.println("Address  :"+m.getAddress());
			   System.out.println("(getSalary )Salary  :"+m.getSalary());
			   m.printSalary();
			   System.out.println("Dipartment:"+m.getDipartment());
		 }
}
			   
			   