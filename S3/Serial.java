import java.io.*;
class Person implements Serializable
{
     private String name;
     private int age;
     public Person(String name,int age)
     {
        this.name=name;
        this.age=age;
     }
     public void display()
     {
        System.out.println(name+age);
     }
}
class Serial
{
   public static void main(String args[])
   {
     try
     {
       Person p=new Person("John",20);
       FileOutputStream f=new FileOutputStream("person.txt");
       ObjectOutputStream ob=new ObjectOutputStream(f);
       ob.writeObject(p);
       f.close();
     }
     catch(IOException e)
     {
       System.out.println(e.getMessage());
     }
   }
}

