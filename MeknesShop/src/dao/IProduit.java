package dao;

import java.io.Serializable;
import java.util.List;

import entites.Produit;

public interface IProduit extends Serializable{

	
	public Produit prodParNom(String nom);
	public List<Produit> prodParCat(String catPro);
	public List<Produit> prodParCatAsc(String catPro);
	public List<Produit> prodParCatDesc(String catPro);
	public List<Produit> prodList();
	
	public int AllProd(String catPro);
	
	public void addProd(Produit p);
	public void updateProd(Produit p);
	public void deleteProd(int id);

	public Produit prodParId(int parseInt);
	public List<Produit> ChercherProduit(String nomPro);
	public Produit getProduit(String id_prod);

}
