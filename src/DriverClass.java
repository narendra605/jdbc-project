import com.pratice.dao.*;
import com.pratice.dto.*;
import java.util.List;
import java.util.Scanner;
public class DriverClass {

	public static void main(String[] args) {
		EmployeeDAOImpl empDAOImpl= new EmployeeDAOImpl();
		List<Employee> employee= empDAOImpl.getAllEmployees();
	
//        for(Employee e: employee) {
//        	System.out.println(e);
//        }
//		System.out.println("Enter the Employee ID:");
		Scanner scan = new Scanner(System.in);
//		int id = scan.nextInt();
//		Employee e = empDAOImpl.getEmployeeById(id);
//        System.out.println(e);
		
//		System.out.println("Enter the Employee id:");
//		int id = scan.nextInt();
//		scan.nextLine();
//		System.out.println("Enter Employee Name: ");
//		String name = scan.nextLine();
//		System.out.println("Enter the Employee Designation: ");
//		String designation = scan.nextLine();
//		System.out.println("Enter the Employee Salary: ");
//		int salary = scan.nextInt();
//		
//		 boolean res =empDAOImpl.insertEmployee(id, name, designation, salary);
//		 System.out.println(res);
//		System.out.println("Enter the Employee Id:");
//		int id = scan.nextInt();
//		System.out.println("Enter the updtaed salary: ");
//		int newSalary = scan.nextInt();
//		Employee e = empDAOImpl.getEmployeeById(id);
//		e.setSalary(newSalary);
//		boolean res = empDAOImpl.updateEmployee(e);
//		System.out.println(res);
		
		System.out.println("Enter the Employee Id to be deleted: ");
		int id = scan.nextInt();
		boolean res = empDAOImpl.deleteEmployee(id);
		System.out.println(res);
	}

}
