package using_multithreading;

public class Jerry extends Thread {
	@Override
	public void run() {
		
		try {
			for (int i = 0; i < 10; i++) {
				System.out.println("BMW");
				Thread.sleep(2000);
			}
			
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
	}
}
