import java.io.*;
class CopyingToAFile {
           public static void main(String args[])
           {
        	   try 
        	   {
        		   FileInputStream fin = new FileInputStream("A.txt");
        		   FileOutputStream fout = new FileOutputStream("B.txt");
        		   int i;
        		   while((i=fin.read())!=-1)
        		   {
        			   fout.write(i);
        			   System.out.print((char)i);  
        		   }
        		   fin.close();
        		   fout.close();
        	   }
        	   catch(FileNotFoundException e)
        	   {
        		   System.out.println(e.getMessage());
        	   }
        	   catch(IOException e) {
        		   System.out.println(e.getMessage());
        	   }
           }
}