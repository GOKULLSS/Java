import java.io.*;
class SumOfIntegersUsingFile {
         public static void main(String args[]) {
        	 try 
        	 {
        		 FileReader fr = new FileReader("number.txt");
        		 BufferedReader br = new BufferedReader(fr);
        		 String s = br.readLine();
        		 String a[]=s.split("\\s+");
        		 Integer sum=0;
        		 for(String e:a) {
        			 sum=sum+Integer.parseInt(e);
        			 
        		 }
        		 System.out.println(sum);
        		 fr.close();
        	 }
        	 catch(FileNotFoundException e) 
        	 {
        			System.out.println(e.getMessage());
        	 }
        	 catch(IOException e)
        	 {
        			System.out.println(e.getMessage());
        	 }
         }
}