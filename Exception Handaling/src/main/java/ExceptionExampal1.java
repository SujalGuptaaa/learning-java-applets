
public class ExceptionExampal1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try {
			String city = null;
			int len = city.length();
			System.out.println("Lenth is :"+len);
		}
		catch(Exception e) {
			System.out.println("there are no value ib city: "+e);
		}
		System.out.println("the end");

	}

}
