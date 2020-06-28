package dao;

import java.io.Serializable;
import java.util.List;

import entites.Panier;

public interface IPanier extends Serializable {
	

	public void addPanier(Panier p1);
	public void deletePanier(int id,int idd);
	public List<Panier> ListPanier(int id_client);
	public Panier getPanier(int id_panier);
	public double total(int id);
	public int totalProd(int id);
	public Panier getPanierClient(int id_client);
}
