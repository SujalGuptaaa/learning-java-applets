
public class EmployeeObj {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int empid;
		String name;
		String dept;
		
		Employee e1 = new Employee();
		e1.setEmpid(10);
		e1.setName("aript");
		e1.setDept("IT");
		
		empid = e1.getEmpid();
		name = e1.getName();
		dept = e1.getDept();
		System.out.println("empid: "+empid);
		System.out.println("Name: "+name);
		System.out.println("dept: "+dept);
		
	}

}
