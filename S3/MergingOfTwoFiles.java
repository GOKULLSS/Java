import java.io.*;
public class MergingOfTwoFiles
{  
  public static void main(String args[])
  {
	try {
          FileInputStream f1 = new FileInputStream("A.txt");
          FileInputStream f2 = new FileInputStream("C.txt");
          FileOutputStream fout = new FileOutputStream("Merge.txt");
          int i;
          while((i=f1.read())!=-1)
          {
        	  fout.write(i);
          }
          while((i=f2.read())!=-1)
          {
        	  fout.write(i);
          }
          f1.close();
          f2.close();
          fout.close();
          FileInputStream fin = new FileInputStream("Merge.txt");
          while((i=fin.read())!=-1)
          {
        	  System.out.print((char)i);
          }
          fin.close();
	}
	catch(FileNotFoundException e) {
		System.out.println(e.getMessage());
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
  }
}
          
          
        		  
