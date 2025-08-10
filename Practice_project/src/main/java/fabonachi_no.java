
public class fabonachi_no {
	public void fabno(int a) {
		int b = 0;
		int c = 1;
		
		for (int i=1; i<=a; i++) {
			int d = b + c;
			b = c;
			c = d;
			System.out.println(d);
		}
	}
}
