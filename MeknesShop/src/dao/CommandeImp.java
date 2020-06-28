package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import entites.Commande;
import entites.Panier;
import entites.Produit;

public class CommandeImp implements ICommande {

	@Override
	public List<Commande> CommandeList() {
		
		List<Commande> Commande = new ArrayList<Commande>();
		Connection conn= SingletonConnection.getConnection();
		try {
			PreparedStatement ps =conn.prepareStatement
					("select * from commande");
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Commande q = new Commande();				
				q.setId_client(rs.getInt("id_client"));
				q.setDateCmd(rs.getString("dateCmd"));
				q.setNumPro(rs.getInt("numPro"));
				q.setNomPro(rs.getString("nomPro"));
				q.setPrixPro(rs.getDouble("prixPro"));
				q.setAdrCl(rs.getString("adrCl"));
				q.setVille(rs.getString("ville"));
				q.setTelCl(rs.getString("telCl"));
				q.setEmailCl(rs.getString("emailCl"));
				q.setTotal(rs.getDouble("total"));
				q.setNomCl(rs.getString("nomCl"));
				q.setPrenomCl(rs.getString("prenomCl"));
				q.setId_cmd(rs.getInt("id_cmd"));

				Commande.add(q);


			}
			ps.close();

		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return Commande;
	}	

	@Override
	public void ModifierCmd(int id_cmd,int id_client, String dateCmd, int numPro) {
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
		("update commande set dateCmd = ? ,numPro = ?  WHERE id_cmd = ?");

			ps.setString(1,dateCmd);
			ps.setInt(2,numPro);
			ps.setInt(3,id_cmd);

			ps.executeUpdate();
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }

	}



	@Override
	public Commande getCmd(int idCmd) {
		Commande q = new Commande();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
	    					("select * from commande where id_cmd = ?");
			ps.setInt(1,idCmd); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {			
				q.setId_client(rs.getInt("id_client"));
				q.setDateCmd(rs.getString("dateCmd"));
				q.setNumPro(rs.getInt("numPro"));
				q.setNomPro(rs.getString("nomPro"));
				q.setPrixPro(rs.getDouble("prixPro"));
				q.setAdrCl(rs.getString("adrCl"));
				q.setVille(rs.getString("ville"));
				q.setTelCl(rs.getString("telCl"));
				q.setEmailCl(rs.getString("emailCl"));
				q.setTotal(rs.getDouble("total"));
				q.setNomCl(rs.getString("nomCl"));
				q.setPrenomCl(rs.getString("prenomCl"));
				q.setId_cmd(rs.getInt("id_cmd"));		
			}
			ps.close();
			
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	    
		return q;
	}

	@Override

	public void deleteCmd(int id_Cmd) {
		 {
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement
		    					("delete from commande WHERE id_cmd= ? ");
				ps.setInt(1,id_Cmd);
				ps.executeUpdate();
				ps.close();
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }			
		}

	}

	@Override
	public List<Commande> ChercherCommnade(int id_cmd) {
			List<Commande> prds = new ArrayList<Commande>();
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement("select * from commande where id_cmd like ?");  
				ps.setInt(1,id_cmd);
				ResultSet rs =ps.executeQuery();
				while(rs.next()) {
					Commande q = new Commande();
					q.setId_client(rs.getInt("id_client"));
					q.setDateCmd(rs.getString("dateCmd"));
					q.setNumPro(rs.getInt("numPro"));
					q.setNomPro(rs.getString("nomPro"));
					q.setPrixPro(rs.getDouble("prixPro"));
					q.setAdrCl(rs.getString("adrCl"));
					q.setVille(rs.getString("ville"));
					q.setTelCl(rs.getString("telCl"));
					q.setEmailCl(rs.getString("emailCl")); 
					q.setTotal(rs.getDouble("total"));
					q.setNomCl(rs.getString("nomCl"));
					q.setPrenomCl(rs.getString("prenomCl"));
					q.setId_cmd(rs.getInt("id_cmd"));				
					prds.add(q);
				}
				ps.close();
				System.out.println("hna");
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }
			return prds;
		}	
	public void addCommande(Commande p1) {
		 
		
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
			 ("insert into commande(id_client,dateCmd,numPro,nomPro,prixPro,adrCl,ville,telCl,emailCl,total,nomCl,prenomCl) values(?,?,?,?,?,?,?,?,?,?,?,?)");

			
			ps.setInt(1,p1.getId_client());
			ps.setString(2,p1.getDateCmd());
			ps.setInt(3,p1.getNumPro());
			ps.setString(4,p1.getNomPro());
			ps.setDouble(5,p1.getPrixPro());
			
			ps.setString(6, p1.getAdrCl());
			ps.setString(7, p1.getVille());
			
			ps.setString(8, p1.getTelCl());
			ps.setString(9, p1.getEmailCl());
			
			ps.setDouble(10, p1.getTotal());
			ps.setString(11, p1.getNomCl());
			ps.setString(12, p1.getPrenomCl());


			
			ps.executeUpdate();
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		
	
}
	}


