
public class Factorial {
	
	public void fact() {
		int b = 5;
		
		for (int i=b; i>=2; i--) {
			b = b*(i-1);
		}
		System.out.println(b);
	}
}
