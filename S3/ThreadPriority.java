import java.lang.*;
class ThreadPriority extends Thread
{
	public void run()
	{
		System.out.println("Inside run method");
	
	}
	public static void main (String args[])
	{
		ThreadPriority t1 = new ThreadPriority();
		ThreadPriority t2 = new ThreadPriority();
		ThreadPriority t3 = new ThreadPriority();
		
		System.out.println(t1.getPriority());
		System.out.println(t3.getPriority());
		
		t2.setPriority(8);
		System.out.println(t2.getPriority());
		
		System.out.println("Current Thread is " + Thread.currentThread().getName());
		System.out.println(Thread.currentThread().getPriority());
		
		Thread.currentThread().setPriority(10);
		System.out.println(Thread.currentThread().getPriority());
	}
}
		