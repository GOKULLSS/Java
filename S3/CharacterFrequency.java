import java.util.Scanner;
class CharacterFrequency 
{
	  public static void main(String args[])
	  {
          Scanner sc=new Scanner(System.in);
          System.out.println("Enter your string");
          String str=sc.nextLine();
          System.out.println("Enter your character");
          char ch = sc.next().charAt(0);
          int count=0;
          for(int i=0;i<str.length();i++)
          {
    	    if(str.charAt(i)==ch)
    	    {
    		    count++;
    	    }
          }
          System.out.println("Count of occurence of "+ch+" = "+count);

	  }
}