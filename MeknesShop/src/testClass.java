

import java.util.ArrayList;
import java.util.List;


import dao.IProduit;
import dao.ProduitImp;
import entites.Produit;

public class testClass {

	public static void main(String[] args) {
		
		 IProduit produitDao; 
		 
		
	    
			produitDao =new ProduitImp(); 
			//polymorphisme
	    		
	
		
		int count = produitDao.AllProd("Smartphones");
		System.out.println(count);
	}

}
