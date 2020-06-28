package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

import entites.Client;
 

public interface IClient {
	
	
	public List<Client> ClientList();	
	public void deleteClient(int id);
	public Client getClient(int id);
	public void ModifierClient(int id_client, String nomCl, String prenomCl, String emailCl ,String mdpCl,String adrCl);
	public boolean login1(String l, String pass);
	public Client getClient1(String l, String pass);
	public void addCl(Client c);
		 



}
