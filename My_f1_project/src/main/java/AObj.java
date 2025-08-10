
public class AObj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int roll;
		String name;
		String branch;
		
		A a1 = new A();
		a1.setRoll(10);
		a1.setName("sujal");
		a1.setBranch("cse");
		
		roll = a1.getRoll();
		name = a1.getName();
		branch = a1.getBranch();
		System.out.println("Rollno: "+roll);
		System.out.println("Name: "+name);
		System.out.print("Branch: "+branch);
	}

}
