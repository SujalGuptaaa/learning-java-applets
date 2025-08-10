
public class ExceptionEx1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			int a = 10;
			int b = 0;
			int c = a/b;
			System.out.println("Division is: "+c);
		}
		catch(Exception e) {
			System.out.println("Exception Handaled : "+e);
		}
		System.out.println("thr end");

	}

}
