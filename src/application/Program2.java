package application;

import java.util.List;
import java.util.Scanner;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

public class Program2 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("=====TESTE 1 : department findById=====");
		DepartmentDao dd = DaoFactory.createDepartmentDao();
		Department dep = dd.findById(2);
		System.out.println(dep);
		
		System.out.println();
		System.out.println("=====TESTE 2 : department findAll=====");
		List<Department> list = dd.findAll();
		for(Department d : list) {
			System.out.println(d);
		}
		
		//System.out.println();
		//System.out.println("=====TESTE 3 : department insert=====");
		//Department newDep = new Department(null, "Costumes");
		//dd.insert(newDep);
		//System.out.println("Department inserted!");
		
		System.out.println();
		System.out.println("=====TESTE 4 : department deleteById=====");
		System.out.print("Enter id for delete test: ");
		int id = sc.nextInt();
		dd.deleteById(id);
		System.out.println("Department deleted!");
		
		System.out.println();
		System.out.println("=====TESTE 5 : department update=====");
		dep = dd.findById(3);
		dep.setName("Kids & Teens");
		dd.update(dep);
		System.out.println("Update completed!");
	}
}
