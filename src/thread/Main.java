package thread;

public class Main {

	public static void main(String[] args) {
		
//		Myclass myclass = new Myclass();
//		Thread thread = new Thread(myclass);  // myclass is implementation class
//		thread.run();
		
		// using lambda expression
		
		Runnable runnable = () -> {      //it impleamrns single abstarct method that is run in rUNNABLE INTERFACE
			for(int i=0; i<=10; i++) {
				System.out.println("Hello "+i);		
			}
		};
		Thread thread = new Thread(runnable);  // runnable is implementation class
		thread.run();
	}

}
