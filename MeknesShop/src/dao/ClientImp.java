package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import entites.Client;

import dao.SingletonConnection;

public class ClientImp implements IClient {
	
	
	
	  public void addCl(Client c) { Connection conn=
	  SingletonConnection.getConnection(); try { PreparedStatement ps
	  =conn.prepareStatement ("insert into client(nomCl,prenomCl,emailCl,mdpCl,adrCl)" +
	  "values(?,?,?,?,?)");
	  
	  ps.setString(1,c.getNomCl());
	  ps.setString(2,c.getPrenomCl());
	  ps.setString(3,c.getEmailCl());
	  ps.setString(4,c.getMdpCl());
	  ps.setString(5,c.getAdrCl());
	  
	  
	  
	  ps.executeUpdate(); ps.close();
	  
	  }catch(SQLException e) { e.printStackTrace(); }
	  
	  }
	 
	
	
	
	
	
	public Client getClient(int id) {
		Client c  = new Client();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
	    					("select * from client where id_client = ?");
			ps.setInt(1,id); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {
				c.setId_client(rs.getInt("id_client"));
				c.setNomCl(rs.getString("nomCl"));
				c.setPrenomCl(rs.getString("prenomCl"));
				c.setMdpCl(rs.getString("mdpCl"));
				c.setEmailCl(rs.getString("emailCl"));
				c.setAdrCl(rs.getString("adrCl"));			
			}
			ps.close();
			
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	    
		return c;
	}
	

	
	@Override
	public List<Client> ClientList() {
		List<Client> Client = new ArrayList<Client>();
		Connection conn= SingletonConnection.getConnection();
		try {
			PreparedStatement ps =conn.prepareStatement
					("select * from client");
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Client c = new Client();				
				c.setId_client(rs.getInt("id_client"));
				c.setNomCl(rs.getString("nomCl"));
				c.setPrenomCl(rs.getString("prenomCl"));
				c.setMdpCl(rs.getString("mdpCl"));
				c.setEmailCl(rs.getString("emailCl"));
				c.setAdrCl(rs.getString("adrCl"));
				

				Client.add(c);
			}
			ps.close();

		}
		catch(SQLException e) {
			e.printStackTrace();
		}
		return Client;

	}
	
	public void deleteClient(int id) {
		 {
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement
		    					("delete from client WHERE id_client= ? ");
				ps.setInt(1,id);
				ps.executeUpdate();
				ps.close();
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }			
		}
	}

	public void ModifierClient(int id_client, String nomCl, String prenomCl, String emailCl ,String mdpCl,String adrCl) {
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
					("update client set nomCl = ? , prenomCl = ?  , emailCl = ? , mdpCl = ?, adrCl = ?  WHERE id_client = ?");
			
			
			ps.setString(1,nomCl);
			ps.setString(2,prenomCl);
			ps.setString(3,emailCl);
			ps.setString(4,mdpCl);		
			ps.setString(5,adrCl);	
			ps.setInt(6,id_client);
			
			ps.executeUpdate();
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    	System.out.println("ALLAHO AKBAR");
	    }
	}
	public Client getClient1(String l, String pwd) {
		Connection connection= SingletonConnection.getConnection();
		Client c  = new Client();
		try {
			PreparedStatement ps = connection.prepareStatement 
					("SELECT id_client, nomCl, prenomCl, adrCl  FROM client WHERE nomCl =? and mdpCl =?");
			ps.setString(1, l);
			ps.setString(2, pwd);
			
            ResultSet rs = ps.executeQuery();		
			if(rs.next()){
				c.setId_client(rs.getInt("id_client"));
				c.setNomCl(rs.getString("nomCl"));
				c.setPrenomCl(rs.getString("prenomCl"));
				c.setAdrCl(rs.getString("adrCl"));
				c.setMdpCl(pwd);		
			}	
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return c;
	}
	
	public boolean login1(String l, String pass) {
		boolean a=false;	
		Connection connection = SingletonConnection.getConnection();
		try {
			PreparedStatement ps  = connection.prepareStatement("SELECT mdpCl FROM client WHERE nomCl=?");
			
			ps.setString(1, l);
			ResultSet rs = ps.executeQuery();
			
			
			if(rs.next() && rs.getString("mdpCl").equals(pass) ){
				a=true;			
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return a;		
	}
	
}
