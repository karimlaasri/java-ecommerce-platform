package dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import entites.Wishlist;

public class WishlistImp implements IWishlist{


		public void addWishlist(Wishlist p1) {
			 
				
				Connection conn= SingletonConnection.getConnection();
			    try {
					PreparedStatement ps =conn.prepareStatement
					 ("insert into wishlist(id_prod,id_client,numPro,nomPro,prixPro,promotion,image) values(?,?,?,?,?,?,?)");
		
					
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

		public List<Wishlist> Listwishlist(int id_client) {
			List<Wishlist> prds = new ArrayList<Wishlist>();
			Connection conn= SingletonConnection.getConnection();
		    try {
				PreparedStatement ps =conn.prepareStatement("select * from wishlist where id_client =?"); // where catPro =?
				ps.setInt(1,id_client);
				ResultSet rs =ps.executeQuery();
			        
				    while(rs.next()) {
					Wishlist c = new Wishlist();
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

		public void deleteWishlist(int id,int idd) {
			// TODO Auto-generated method stub
			 {
					Connection conn= SingletonConnection.getConnection();
				    try {
						PreparedStatement ps =conn.prepareStatement
				    					("delete from wishlist WHERE id_prod= ? && id_client= ? ");
						ps.setInt(1,id);
						ps.setInt(2,idd);
						ps.executeUpdate();
						ps.close();
				    
				    }catch(SQLException e) {
				    	e.printStackTrace();
				    }			
				}

			}
		public Wishlist getWishlist(int id_wish) {

			Wishlist c = new Wishlist();
			Connection conn= SingletonConnection.getConnection();
			try {
				PreparedStatement ps =conn.prepareStatement
						("select * from wishlist where id_wish = ?");
				ps.setInt(1,id_wish); 
				ResultSet rs =ps.executeQuery();
				if(rs.next()) {
					c.setId_wish(rs.getInt("id_wish"));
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
		

		public double total(int id) {
			double Nbr=0;
			Connection conn=SingletonConnection.getConnection();
			try {
				Statement st=conn.createStatement();
				ResultSet rs=st.executeQuery("SELECT SUM(prixPro) AS total FROM wishlist where id_client = "+id);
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
				ResultSet rs=st.executeQuery("SELECT COUNT(*) AS total FROM wishlist where id_client = "+id);
				 while(rs.next()){
					 Nbr = rs.getInt("total");
				 }
				st.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
			return Nbr;
		}
		public Wishlist getWishClient(int id_client) {

			Wishlist c = new Wishlist();
			Connection conn= SingletonConnection.getConnection();
			try {
				PreparedStatement ps =conn.prepareStatement
						("select * from wishlist where id_client = ?");
				ps.setInt(1,id_client); 
				ResultSet rs =ps.executeQuery();
				if(rs.next()) {
					c.setId_wish(rs.getInt("id_wish"));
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

		@Override
		public void deletewishlist(int id, int idd) {
			// TODO Auto-generated method stub
			
		}

		@Override
		public void deleteWish(int id) {
			 {
					Connection conn= SingletonConnection.getConnection();
				    try {
						PreparedStatement ps =conn.prepareStatement
				    					("delete from wishlist WHERE id_prod= ? ");
						ps.setInt(1,id);
						ps.executeUpdate();
						ps.close();
				    
				    }catch(SQLException e) {
				    	e.printStackTrace();
				    }			
				}

			}
	}
		

			
		
		
		
		




