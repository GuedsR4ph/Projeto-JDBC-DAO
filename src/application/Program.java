package application;

import java.util.Date;
import java.util.List;
import java.util.Scanner;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Department;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		SellerDao sd = DaoFactory.createSellerDao();
		System.out.println("=====TEST 1: seller findById =====");
		Seller seller = sd.findById(3);
		
		System.out.println(seller);
		
		System.out.println();
		System.out.println("=====TEST 2: seller findByDepartment =====");
		Department department =  new Department(5, null);
		List<Seller> list = sd.findByDepartment(department);
		for (Seller s : list) {
			System.out.println(s);
		}
		
		System.out.println();
		System.out.println("=====TEST 3: seller findAll =====");
		list = sd.findAll();
		for (Seller s : list) {
			System.out.println(s);
		}
		
		System.out.println();
		System.out.println("=====TEST 4: seller insert =====");
		Seller newSeller = new Seller(null, "Giovanna Almeida", "giovannaalmeida@gmail.com",new Date(), 3050.00, department);
		sd.insert(newSeller);
		System.out.println("Inserted! New id = "+newSeller.getId());
		
		System.out.println();
		System.out.println("=====TEST 5: seller update =====");
		seller = sd.findById(1);
		seller.setName("Bianca Silva");
		seller.setEmail("biancasilva@gmail.com");
		sd.update(seller);
		System.out.println("Update completed!");
		
		System.out.println();
		System.out.println("=====TEST 6: seller delete =====");
		System.out.print("Enter id for delete test: ");
		int id = sc.nextInt();
		sd.deleteById(id);
		System.out.println("Delete completed!");
		
		sc.close();
		
	}
}
