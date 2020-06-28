package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entites.Produit;





public class ProduitImp implements IProduit {

	@Override
	public Produit prodParNom(String nom) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Produit> prodParCat(String catPro) {
		List<Produit> prds = new ArrayList<Produit>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from produit where catPro =?"); // where catPro =?
			ps.setString(1,catPro);
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Produit c = new Produit();
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));				
				prds.add(c);
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prds;
	}

	@Override
	public void addProd(Produit p) {
		
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement
				 ("insert into produit(numPro,nomPro,prixPro,catPro,promotion,desProd,image)"
				 		+ "values(?,?,?,?,?,?,?)");
				
			
				ps.setInt(1,p.getNumPro());
				ps.setString(2,p.getNomPro());
				ps.setFloat(3,p.getPrixPro());
				ps.setString(4,p.getCatPro());
				ps.setInt(5,p.getPromotion());
				ps.setString(6,p.getDesProd());
				ps.setString(7,p.getImage());
				
				ps.executeUpdate();
				ps.close();
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }
			
		
	}

	@Override
	public void updateProd(Produit p) {
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
					("update produit set numPro = ? ,nomPro = ? ,prixPro = ? ,catPro = ? , promotion = ? ,desProd = ? , image= ? WHERE id_prod = ?");
			
			
			ps.setInt(1,p.getNumPro());
			ps.setString(2,p.getNomPro());
			ps.setFloat(3,p.getPrixPro());
			ps.setString(4,p.getCatPro());
			ps.setInt(5,p.getPromotion());
			ps.setString(6,p.getDesProd());
			ps.setString(7,p.getImage());
			ps.setInt(8,p.getId_prod());
			ps.executeUpdate();
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	}

	@Override
	public void deleteProd(int id) {
		 {
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement
		    					("delete from produit WHERE id_prod= ? ");
				ps.setInt(1,id);
				ps.executeUpdate();
				ps.close();
		    
		    }catch(SQLException e) {
		    	e.printStackTrace();
		    }			
		}

	}

	@Override
	public Produit prodParId(int id) {
		
		Produit c = new Produit();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
	    					("select * from produit where id_prod = ?");
			ps.setInt(1,id); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getFloat("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setCatPro(rs.getString("catPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));			
			}
			ps.close();
			
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	    
		return c;
	}
	public Produit getProd(String id) {
		
		Produit c = null;
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
	    					("select * from produit where nomPro=?");
			ps.setString(1,id); 
			ResultSet rs =ps.executeQuery();
			if(rs.next()) {
				c= new Produit();
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getFloat("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setCatPro(rs.getString("catPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));
				
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
	    
		return c;
	}


	@Override
	public List<Produit> prodList() {
		List<Produit> prods = new ArrayList<Produit>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement
	    					("select * from produit");
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Produit c = new Produit();				
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getFloat("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setCatPro(rs.getString("catPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));		
				
				
				prods.add(c);
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prods;
	}
		
	@Override
	public List<Produit> ChercherProduit (String nomPro) {
		List<Produit> prds = new ArrayList<Produit>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from produit where nomPro like ?");  
			ps.setString(1,"%"+nomPro+"%");
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Produit c = new Produit();
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));				
				prds.add(c);
			}
			ps.close();
			System.out.println("hna");
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prds;
	}

	@Override
	public Produit getProduit(String id_prod) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Produit> prodParCatAsc(String catPro) {
		List<Produit> prds = new ArrayList<Produit>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from produit where catPro =? order by prixPro asc"); // where catPro =?
			ps.setString(1,catPro);
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Produit c = new Produit();
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));				
				prds.add(c);
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prds;
	}

	@Override
	public List<Produit> prodParCatDesc(String catPro) {
		List<Produit> prds = new ArrayList<Produit>();
		Connection conn= SingletonConnection.getConnection();
	    try {
			PreparedStatement ps =conn.prepareStatement("select * from produit where catPro =? order by prixPro desc"); // where catPro =?
			ps.setString(1,catPro);
			ResultSet rs =ps.executeQuery();
			while(rs.next()) {
				Produit c = new Produit();
				c.setId_prod(rs.getInt("id_prod"));
				c.setNumPro(rs.getInt("numPro"));
				c.setPrixPro(rs.getInt("prixPro"));
				c.setNomPro(rs.getString("nomPro"));
				c.setImage(rs.getString("image"));
				c.setPromotion(rs.getInt("promotion"));
				c.setDesProd(rs.getString("desProd"));				
				prds.add(c);
			}
			ps.close();
	    
	    }catch(SQLException e) {
	    	e.printStackTrace();
	    }
		return prds;
	}

	public int AllProd(String catPro) {
		int Nbr=0;
		Connection conn= SingletonConnection.getConnection();
		try {
			
			
	PreparedStatement ps =conn.prepareStatement("SELECT COUNT(*) as total FROM produit WHERE catPro = ?");
	ps.setString(1,catPro);
	ResultSet rs=ps.executeQuery();
	
    while(rs.next()){
	Nbr = rs.getInt("total");
	}
	ps.close();
 
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return Nbr;
	}
	
	

		
	
		
		
		
		
		

}
