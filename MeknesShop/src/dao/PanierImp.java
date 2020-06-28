package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entites.Panier;
import entites.Produit;
;

public class PanierImp implements IPanier{
 
	

	public void addPanier(Panier p1) {
		 
			
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement
				 ("insert into panier(id_prod,id_client,numPro,nomPro,prixPro,promotion,image) values(?,?,?,?,?,?,?)");
	
				
				ps.setInt(1,p1.getid_prod());
				ps.setInt(2,p1.getid_client());
				ps.setInt(3,p1.getNumPro());
				ps.setString(4,p1.getNomPro());
				ps.setDouble(5,p1.getPrixPro());
				ps.setInt(6,p1.getPromotion());
				ps.setString(7,p1.getImage());
				
				ps.executeUpdate();
				ps.close();
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }
			
		
	}

	public List<Panier> ListPanier(int id_client) {
		List<Panier> prds = new ArrayList<Panier>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from panier where id_client =?"); // where catPro =?
			ps.setInt(1,id_client);
			ResultSet rs =ps.executeQuery();
		        
			    while(rs.next()) {
				Panier c = new Panier();
				c.setid_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setPromotion(rs.getInt("promotion"));
				c.setImage(rs.getString("image"));

				prds.add(c);
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prds;
	}

	@Override
	public void deletePanier(int id,int idd) {
		// TODO Auto-generated method stub
		 {
				Connection conn= SingletonConnection.getConnection();
			    try {
					PreparedStatement ps =conn.prepareStatement
			    					("delete from panier WHERE id_prod= ? && id_client= ? ");
					ps.setInt(1,id);
					ps.setInt(2,idd);
					ps.executeUpdate();
					ps.close();
			    
			    }catch(SQLException e) {
			    	e.printStackTrace();
			    }			
			}

		}
	public Panier getPanier(int id_panier) {

		Panier c = new Panier();
		Connection conn= SingletonConnection.getConnection();
		try {
			PreparedStatement ps =conn.prepareStatement
					("select * from panier where id_panier = ?");
			ps.setInt(1,id_panier); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {
				c.setId_panier(rs.getInt("id_panier"));
				c.setid_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setPromotion(rs.getInt("promotion"));
				c.setImage(rs.getString("image"));

			}
			ps.close();

		}catch(SQLException e) {
			e.printStackTrace();
		}

		return c;
	}
	public List<Panier> getListPanier (int id_panier) {
		List<Panier> panier = new ArrayList<Panier>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from panier where id_panier = ?");  
			ps.setInt(1,id_panier);
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Panier c = new Panier();
				c.setId_panier(rs.getInt("id_panier"));
				c.setid_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setPromotion(rs.getInt("promotion"));
				c.setImage(rs.getString("image"));		
				panier.add(c);
			}
			ps.close();
			System.out.println("hna");
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return panier;
	}

	@Override
	public double total(int id) {
		double Nbr=0;
		Connection conn=SingletonConnection.getConnection();
		try {
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("SELECT SUM(prixPro) AS total FROM panier where id_client = "+id);
			 while(rs.next()){
				 Nbr = rs.getInt("total");
			 }
			st.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Nbr;
	}
	
	public int totalProd(int id) {
		int Nbr=0;
		Connection conn=SingletonConnection.getConnection();
		try {
			Statement st=conn.createStatement();
			ResultSet rs=st.executeQuery("SELECT COUNT(*) AS total FROM panier where id_client = "+id);
			 while(rs.next()){
				 Nbr = rs.getInt("total");
			 }
			st.close();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return Nbr;
	}
	public Panier getPanierClient(int id_client) {

		Panier c = new Panier();
		Connection conn= SingletonConnection.getConnection();
		try {
			PreparedStatement ps =conn.prepareStatement
					("select * from panier where id_client = ?");
			ps.setInt(1,id_client); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {
				c.setId_panier(rs.getInt("id_panier"));
				c.setid_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setPromotion(rs.getInt("promotion"));
				c.setImage(rs.getString("image"));

			}
			ps.close();

		}catch(SQLException e) {
			e.printStackTrace();
		}

		return c;
	}
}
	

		
	
	
	
	


