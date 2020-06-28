package dao;

import java.io.Serializable;
import java.util.List;

import entites.Wishlist;

public interface IWishlist extends Serializable{

	
	
	public void addWishlist(Wishlist p1);
	public void deletewishlist(int id,int idd);
	public List<Wishlist> Listwishlist(int id_client);
	public Wishlist getWishlist(int id_wish); 
	public double total(int id);
	public int totalProd(int id);
	public Wishlist getWishClient(int id_client);
	public void deleteWish(int parseInt);
}
