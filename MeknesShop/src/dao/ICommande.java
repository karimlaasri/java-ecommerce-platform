package dao;

import java.util.List;

import entites.Commande;
import entites.Produit;

public interface ICommande {

	
	
	
	public List<Commande> CommandeList();
	public void ModifierCmd(int id_cmd,int id_client, String dateCmd, int numPro );
	public void deleteCmd(int id_Cmd);
    public Commande getCmd(int idCmd);
	public List<Commande> ChercherCommnade(int id_cmd);
	public void addCommande(Commande p1);

}
