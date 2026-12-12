package application;

import java.util.List;

import model.dao.DaoFactory;
import model.dao.DepartmentDao;
import model.entities.Department;

public class Program2 {
	public static void main(String[] args) {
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
	}
}
