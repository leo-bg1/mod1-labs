package lab15;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Program {

	public static void main(String[] args) {
		
		Counter counter = new Counter();
		
		ExecutorService executor = Executors.newFixedThreadPool(5);
		
		for (int i = 0; i < 5; i++) {
			executor.submit(new Worker(counter));

		}
		
		executor.shutdown();
		
	try {
		executor.awaitTermination(1, TimeUnit.MINUTES);
	    } catch (InterruptedException e) {
	    	e.printStackTrace();
	}
	
System.out.println("Finalvalue: " + counter.getValue());

	}

}
