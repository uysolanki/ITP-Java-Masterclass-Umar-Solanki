package multithreadingdemo;

public class ThreadDriverApp {

	public static void main(String[] args) {
		Numeric1000 thread1=new Numeric1000("Romea");
		Numeric5000 thread2=new Numeric5000("Charlie");
		
//		thread1.setName("Alpha");
//		thread2.setName("Beta");
		thread1.start();
		thread2.start();
		
		//thread1.setName("Alpha");
		
		System.out.println(Thread.currentThread().getName());
		
//		Numeric2000 thread3=new Numeric2000();
//		Numeric3000 thread4=new Numeric3000();
//		
//		Thread tx1=new Thread(thread3);
//		tx1.start();
//		
//		Thread tx2=new Thread(thread4);
//		tx2.start();
		
		
//		Runnable thread3=()->{
//			for (int i = 9000; i <= 10000; i++) // start to end
//			{
//				System.out.println("\t\t" + i);
//			}
//		};
//		
//		
//		Runnable thread4=()->{
//			for (int i = 8000; i <= 9000; i++) // start to end
//			{
//				System.out.println("\t" + i);
//			}
//		};
//		
//
//		Thread tx1=new Thread(thread3);
//		tx1.start();
//		
//		Thread tx2=new Thread(thread4);
//		tx2.start();
		//main
		//Thread-0
		//Thread-1
	}

}
