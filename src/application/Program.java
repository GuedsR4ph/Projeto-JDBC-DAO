package application;

import model.dao.DaoFactory;
import model.dao.SellerDao;
import model.entities.Seller;

public class Program {

	public static void main(String[] args) {
		
		SellerDao sd = DaoFactory.createSellerDao();
		System.out.println("=====TEST 1: seller findById =====");
		Seller seller = sd.findById(9);
		
		System.out.println(seller);
		
	}
}
