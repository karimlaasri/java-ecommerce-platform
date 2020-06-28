package web;

import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import dao.ProduitImp;
import dao.WishlistImp;
import entites.Client;
import entites.Commande;
import entites.Panier;
import entites.Produit;
import entites.Wishlist;
import dao.ClientImp;
import dao.CommandeImp;
import dao.IClient;
import dao.ICommande;
import dao.IPanier;
import dao.IProduit;
import dao.IWishlist;
import dao.PanierImp;


@WebServlet({"/Smartphones","/SmartTv","/CamPro","/Pc","/Acceuil","/PcB","/contact","/propos","/produitdetails","/Accesoires",
	"/ajouterPanier","/dejainscrit","/listProdAd","/ajout_produit","/supprimer_produit",
	"/edit_produit","/ConsoleJ","/AudioC","/Project","/Edit_produit","/modifier_Produit","/listCmd","/modifier_commande","/edit_commande",
	"/supprimer_commande","/listClient","/supprimer_Client","/modifier_client","/edit_client","/ChercherProduit","/SeConnecter","/login",
	"/deconnection","/ChercherProduitClient","/ChercherCommande","/ajout_panier",
	"/supprimer_panier","/commande","/ajout_Commande","/creecompte","/supprimer_panier1","/sort","/sortacces","/sortAudio","/sortCam","/sortConsole",
	"/sortPcB","/sortPc","/sortProject","/sortSmartTv","/ajout_wish","/wishlist","/deletewish"})
public class Servlet extends HttpServlet {
      
	     IClient clientDao;
		IProduit produitDao;
		ICommande commandeDao;
		HttpSession session;
		IPanier panierDao;
		IWishlist wishDao;
	public void init() throws ServletException {
		

		produitDao =new ProduitImp(); 
	    clientDao = new ClientImp();
	    commandeDao = new CommandeImp();
        panierDao = new PanierImp();
        wishDao = new WishlistImp();
	} 


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub

		//listPro item
		
if(request.getServletPath().equals("/deletewish")) {
	String val = request.getParameter("id_p");

			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");

			 if(utilisateurConnecte == null){
				request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);
				
			}				
				if(utilisateurConnecte != null) {

				wishDao.deleteWish(Integer.parseInt(val));
//
				List<Wishlist> Wishlist =  wishDao.Listwishlist(utilisateurConnecte.getId_client());
			request.setAttribute("Wishlist", Wishlist );
				request.setAttribute("id", utilisateurConnecte.getId_client() ); 
//				
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("panier", panier );
				request.setAttribute("succes", "Le produit a été bien supprimé du Wishlist" );

				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		      request.setAttribute("total1", totalProd );


				request.getRequestDispatcher("WEB-INF/wish.jsp").forward(request, response);

		}
				
		}
		if(request.getServletPath().equals("/sort")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Smartphones");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Smartphones");
			} 
			request.setAttribute("listProd", listProd ); 
			int AllProd = produitDao.AllProd("Smartphones");
			 request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/boutique.jsp").forward(request, response);
		}
		
		if(request.getServletPath().equals("/sortacces")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Accessoires");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Accessoires");
			} 
			request.setAttribute("listAc", listProd ); 
			int AllProd = produitDao.AllProd("Accessoires");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/Accesoires.jsp").forward(request, response);
		}
	
		
		if(request.getServletPath().equals("/sortAudio")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Casque");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Casque");
			} 
			request.setAttribute("listCasque", listProd ); 
			
			int AllProd = produitDao.AllProd("Casque");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/AudioC.jsp").forward(request, response);
		}
		if(request.getServletPath().equals("/sortCam")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("CamPro");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("CamPro");
			} 
			request.setAttribute("listCam", listProd ); 
			
			int AllProd = produitDao.AllProd("CamPro");
			 request.setAttribute("AllProd", AllProd);
			 
			 
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/CamProjsp.jsp").forward(request, response);
		}
		
		
		if(request.getServletPath().equals("/sortConsole")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Console");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Console");
			} 
			request.setAttribute("listConsole", listProd ); 
			
			int AllProd = produitDao.AllProd("Console");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/ConsoleJ.jsp").forward(request, response);
		}
		if(request.getServletPath().equals("/sortPcB")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("PcB");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("PcB");
			} 
			request.setAttribute("listPcB", listProd ); 
			
			int AllProd = produitDao.AllProd("PcB");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/PcB.jsp").forward(request, response);
		}
		if(request.getServletPath().equals("/sortPc")) {
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Pc");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Pc");
			} 
			request.setAttribute("listPc", listProd ); 
			
			int AllProd = produitDao.AllProd("Pc");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/PcP.jsp").forward(request, response);
		}
	
		if(request.getServletPath().equals("/sortProject")) {
			
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("Projecteur");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("Projecteur");
			} 
			request.setAttribute("listProject", listProd ); 
			
			int AllProd = produitDao.AllProd("Projecteur");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/Project.jsp").forward(request, response);
		}
       if(request.getServletPath().equals("/sortSmartTv")) {
			
			String val = request.getParameter("select");
			List<Produit> listProd=new ArrayList<Produit>();
			 
			if(val.equals("desc")) {
				 listProd =  produitDao.prodParCatDesc("SmartTv");
			}else if(val.equals("asc")) {
				listProd =  produitDao.prodParCatAsc("SmartTv");
			} 
			request.setAttribute("listTv", listProd ); 
			
			int AllProd = produitDao.AllProd("SmartTv");
			 request.setAttribute("AllProd", AllProd);
			
			 Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}
			request.getRequestDispatcher("WEB-INF/SmartTv.jsp").forward(request, response);
		}
		
		 

       
		if(request.getServletPath().equals("/Smartphones")) {
			
			List<Produit> listProd =  produitDao.prodParCat("Smartphones");
			request.setAttribute("listProd", listProd ); 
			
			int AllProd = produitDao.AllProd("Smartphones");
			request.setAttribute("AllProd", AllProd);
			
			
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
			List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			request.setAttribute("id", utilisateurConnecte.getId_client() );
			
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
	      
	       
	        
	      		
		}
			request.getRequestDispatcher("WEB-INF/boutique.jsp").forward(request, response);
			
		}
		

 

		if(request.getServletPath().equals("/SmartTv")) {
			List<Produit> listTv =  produitDao.prodParCat("SmartTV");
			request.setAttribute("listTv", listTv );
			int AllProd = produitDao.AllProd("SmartTv");
		    request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
			
			List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/SmartTv.jsp").forward(request, response);
			
		}
		

		if(request.getServletPath().equals("/CamPro")) {
			List<Produit> listCam =  produitDao.prodParCat("CamPro");
			request.setAttribute("listCam", listCam ); 
			int AllProd = produitDao.AllProd("CamPro");
		    request.setAttribute("AllProd", AllProd);
		    
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/CamProjsp.jsp").forward(request, response);
			
		}

		if(request.getServletPath().equals("/Pc")) {
			List<Produit> listPc =  produitDao.prodParCat("Pc");
			request.setAttribute("listPc", listPc );
			int AllProd = produitDao.AllProd("Pc");
		    request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/PcP.jsp").forward(request, response);
			
		}

		if(request.getServletPath().equals("/Acceuil")) {

			
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
			List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("listPanier", listPanier );
			
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
	        request.setAttribute("id", utilisateurConnecte.getId_client());
			
		}
			
			request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);


	}
		  
		   
		    if(request.getServletPath().equals("/commande")) {
		    	
		    	Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
		        if(utilisateurConnecte != null) {
				List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("listPanier", listPanier );
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );
		        
		        request.setAttribute("client", utilisateurConnecte);
		        		
				}
		    	
			request.getRequestDispatcher("WEB-INF/commande.jsp").forward(request, response);


	}
  if(request.getServletPath().equals("/contact")) {
		    	
		    	Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
		        if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("panier", panier );
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );
		        
		        request.setAttribute("client", utilisateurConnecte);
		        		
				}
		    	
			request.getRequestDispatcher("WEB-INF/contact.jsp").forward(request, response);


	}

		
		
		
		if(request.getServletPath().equals("/propos")) {

			request.getRequestDispatcher("WEB-INF/propos.jsp").forward(request, response);

		}
		
		if(request.getServletPath().equals("/ajouterPanier")) {

			request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);

		}
		if(request.getServletPath().equals("/SeConnecter")) {

			request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);

		}

		if(request.getServletPath().equals("/creecompte")) {

			request.getRequestDispatcher("WEB-INF/senregistrer.jsp").forward(request, response);

		}
		

		if(request.getServletPath().equals("/dejainscrit")) {

			request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);

		}
		
		
		if(request.getServletPath().equals("/Edit_produit")) {

			request.getRequestDispatcher("WEB-INF/Edit_produit.jsp").forward(request, response);

		}
		
		
		if(request.getServletPath().equals("/Accesoires")) {
			List<Produit> listAc =  produitDao.prodParCat("Accessoires");
			request.setAttribute("listAc", listAc );
			int AllProd = produitDao.AllProd("Accessoires");
		    request.setAttribute("AllProd", AllProd);
			
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/Accesoires.jsp").forward(request, response);

		}
		
		
		if(request.getServletPath().equals("/produitdetails")) {
			
			String idProd = request.getParameter("id_p");
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			 if(utilisateurConnecte == null){
				request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);
			}
				Produit prodAffichee = produitDao.prodParId(Integer.parseInt(idProd)); 
				request.setAttribute("produit", prodAffichee);	
				
				if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("panier", panier );
				request.setAttribute("id", utilisateurConnecte.getId_client());
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );
		        
			request.getRequestDispatcher("WEB-INF/produitdetails.jsp").forward(request, response);

		}

				
		} 
       if(request.getServletPath().equals("/wishlist")) {
			

			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");

			 if(utilisateurConnecte == null){
				request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);
				
			}				
				if(utilisateurConnecte != null) {

				
//
				List<Wishlist> Wishlist =  wishDao.Listwishlist(utilisateurConnecte.getId_client());
			request.setAttribute("Wishlist", Wishlist );
				request.setAttribute("id", utilisateurConnecte.getId_client() ); 
//				
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("panier", panier );


				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		      request.setAttribute("total1", totalProd );


				request.getRequestDispatcher("WEB-INF/wish.jsp").forward(request, response);

		}
				
		}
		
		if(request.getServletPath().equals("/supprimer_panier")) {
			try {
				Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
				String id_panier = request.getParameter("id_p");
				panierDao.deletePanier(Integer.parseInt(id_panier),utilisateurConnecte.getId_client());
				
				List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("listPanier", listPanier ); 
				
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );
				
				request.setAttribute("succes", "votre produit a été bien supprimé de panier");	
			} catch (Exception e) {
				request.setAttribute("erreur", "Une erreur est survenue lors de la suppression du produit ");	
			} finally {
				
				request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);
			}}
		if(request.getServletPath().equals("/supprimer_panier1")) {
			try {
				Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
				String id_panier = request.getParameter("id_p");
				panierDao.deletePanier(Integer.parseInt(id_panier),utilisateurConnecte.getId_client());
				
				List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("listPanier", listPanier ); 
				
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );
		        request.setAttribute("client", utilisateurConnecte);

				
				request.setAttribute("succes", "votre produit a été bien supprimé de panier");	
			} catch (Exception e) {
				request.setAttribute("erreur", "Une erreur est survenue lors de la suppression du produit ");	
			} finally {
				
				request.getRequestDispatcher("WEB-INF/commande.jsp").forward(request, response);
			}}
		
		
		if(request.getServletPath().equals("/modifier_Produit")) {
			String idProd = request.getParameter("id_prod");
	  
				Produit prodAffichee = produitDao.prodParId(Integer.parseInt(idProd)); 
				
				request.setAttribute("produit", prodAffichee);			
			request.getRequestDispatcher("WEB-INF/Edit_produit.jsp").forward(request, response);

		}
		
		
		if(request.getServletPath().equals("/modifier_commande")) {
			String id_cmd = request.getParameter("id_cmd");
	  
				Commande commandeAfficher = commandeDao.getCmd(Integer.parseInt(id_cmd)); 
				
				request.setAttribute("commande", commandeAfficher);			
			request.getRequestDispatcher("WEB-INF/modifier_commande.jsp").forward(request, response);

		}
		
		if(request.getServletPath().equals("/modifier_client")) {
			String id_client = request.getParameter("id_client");
	  
			Client clientAfficher = clientDao.getClient(Integer.parseInt(id_client)); 
				
				request.setAttribute("client", clientAfficher);			
			request.getRequestDispatcher("WEB-INF/modifierCl.jsp").forward(request, response);

		}
		
		
		
		if(request.getServletPath().equals("/PcB")) {
			List<Produit> listPcB =  produitDao.prodParCat("PcB");
			request.setAttribute("listPcB", listPcB );
			int AllProd = produitDao.AllProd("PcB");
		    request.setAttribute("AllProd", AllProd);
			
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/PcB.jsp").forward(request, response);
			
		}
		if(request.getServletPath().equals("/listProdAd")) {
			List<Produit> listProAd =  produitDao.prodList();
			request.setAttribute("listProAd", listProAd ); 
			request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);
			
		}
		if(request.getServletPath().equals("/listCmd")) {
			List<Commande> listCmd =  commandeDao.CommandeList();
			request.setAttribute("listCmd", listCmd ); 
			
			request.getRequestDispatcher("WEB-INF/CommandeAd.jsp").forward(request, response);
			
		}
		
		
		if(request.getServletPath().equals("/listClient")) {
			List<Client> listClient =  clientDao.ClientList();
			request.setAttribute("listClient", listClient ); 
			request.getRequestDispatcher("WEB-INF/ClientAd.jsp").forward(request, response);
			
		}
		
		if(request.getServletPath().equals("/deconnection")){
			
			session = request.getSession();
			session.invalidate();
			
			request.setAttribute("succes", "Vous vous êtes bien déconnecté(e)");
			
			// Redirection vers la page d'acceuil
			request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);
		}
		
		if(request.getServletPath().equals("/ConsoleJ")) {
			List<Produit> listConsole =  produitDao.prodParCat("Console");
			request.setAttribute("listConsole", listConsole );
			int AllProd = produitDao.AllProd("Console");
		    request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/ConsoleJ.jsp").forward(request, response);
			
		}
		if(request.getServletPath().equals("/AudioC")) {
			List<Produit> listCasque =  produitDao.prodParCat("Casque");
			request.setAttribute("listCasque", listCasque ); 
			int AllProd = produitDao.AllProd("Casque");
		    request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/AudioC.jsp").forward(request, response);
			
		}
		if(request.getServletPath().equals("/Project")) {
			List<Produit> listProject =  produitDao.prodParCat("Projecteur");
			request.setAttribute("listProject", listProject ); 
			int AllProd = produitDao.AllProd("Projecteur");
		    request.setAttribute("AllProd", AllProd);
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			if(utilisateurConnecte != null) {
				List<Panier> panier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("panier", panier );
			double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );

			}
			request.getRequestDispatcher("WEB-INF/Project.jsp").forward(request, response);
			
		}
		
		if(request.getServletPath().equals("/ajout_panier")) {
			try {
				
				int id_prod =Integer.parseInt(request.getParameter("id_p"));
				int id_client =Integer.parseInt(request.getParameter("id_u"));	
				
				Produit p=produitDao.prodParId(id_prod);
				String nomPro = p.getNomPro();
				int numPro = p.getNumPro();
				double prixPro =  p.getPrixPro();
				int promotion = p.getPromotion();
				String image = p.getImage();
			
				
				Panier nouveauPanier = new Panier(id_client,id_prod,numPro,nomPro,prixPro,promotion,image);
				panierDao.addPanier(nouveauPanier);
				Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
				if(utilisateurConnecte != null) {
				List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
				request.setAttribute("listPanier", listPanier );
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );

				}

				
						
				
			} catch (Exception e) {
				 e.printStackTrace();
		}
			
			request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);

}
		
		
		if(request.getServletPath().equals("/ajout_wish")) {
			try {
				Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
				if(utilisateurConnecte != null) {
				int id_prod =Integer.parseInt(request.getParameter("id_p"));
				int id_client =Integer.parseInt(request.getParameter("id_u"));	
				
				Produit p=produitDao.prodParId(id_prod);
				String nomPro = p.getNomPro();
				int numPro = p.getNumPro();
				double prixPro =  p.getPrixPro();
				int promotion = p.getPromotion();
				String image = p.getImage();
			
				
				Wishlist nouveauwish = new Wishlist(id_client,id_prod,numPro,nomPro,prixPro,promotion,image);
				wishDao.addWishlist(nouveauwish);
				
				List<Wishlist> listWish =  wishDao.Listwishlist(utilisateurConnecte.getId_client());
				request.setAttribute("listwish", listWish );
				request.setAttribute("id", utilisateurConnecte.getId_client() );

				
				
				double total1 = panierDao.total(utilisateurConnecte.getId_client());
		        request.setAttribute("total", total1 );
		        
		        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
		        request.setAttribute("total1", totalProd );		       

				}		
			} catch (Exception e) {
				 e.printStackTrace();
		}
			
			request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);

}
		
		if(request.getServletPath().equals("/supprimer_produit")) {
			try {
				String idProd = request.getParameter("id_prod");
				produitDao.deleteProd(Integer.parseInt(idProd));
				
				List<Produit> listProAd =  produitDao.prodList();
				request.setAttribute("listProAd", listProAd );
				
				request.setAttribute("succes", "votre voyage a été bien supprimé");	
			} catch (Exception e) {
				request.setAttribute("erreur", "Une erreur est survenue lors de la suppression du voyage ");	
			} finally {
				request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);
			}	
		}
		if(request.getServletPath().equals("/supprimer_commande")) {
			try {
				String id_cmd = request.getParameter("id_Cmd");
				commandeDao.deleteCmd(Integer.parseInt(id_cmd));
				
				List<Commande> listCmd =  commandeDao.CommandeList();
				request.setAttribute("listCmd", listCmd );
				
				request.setAttribute("succes", "votre voyage a été bien supprimé");	
			} catch (Exception e) {
				request.setAttribute("erreur", "Une erreur est survenue lors de la suppression du voyage ");	
			} finally {
				request.getRequestDispatcher("WEB-INF/CommandeAd.jsp").forward(request, response);
			}}
	
	
		if(request.getServletPath().equals("/supprimer_Client")) {
			try {
				String id_client = request.getParameter("id_client");
				clientDao.deleteClient(Integer.parseInt(id_client));
				
				List<Client> listClient =  clientDao.ClientList();
				request.setAttribute("listClient", listClient ); 
				
				request.setAttribute("succes", "votre voyage a été bien supprimé");	
			} catch (Exception e) {
				request.setAttribute("erreur", "Une erreur est survenue lors de la suppression du voyage ");	
			} finally {
				request.getRequestDispatcher("WEB-INF/ClientAd.jsp").forward(request, response);
			}}
		
		
		
		
		
		
		
		
		
		
		}


		
		
		
		
	

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		
		
		if(request.getServletPath().equals("/login")) {
			String exceptionContent = "Une erreur est survenue lors de l'authentification";
			try{
				String l = request.getParameter("nomCl");
				String pass = request.getParameter("pass");
				boolean status = false;
				status=clientDao.login1(l, pass);
				
				if(l.equals("karim") && pass.equals("123")) {
					List<Produit> listProAd =  produitDao.prodList();
					request.setAttribute("listProAd", listProAd );			
					request.setAttribute("succes", "Bienvenue Laasri! Vous vous êtes bien authentifié");
					
					request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);
				}else if(status == true){
					// crée la session
					session = request.getSession();
					// on met dedans l'utilisateur authentifié maintenant qu'on sait qu'il existe dans notre base de données
					Client utilisateur = clientDao.getClient1(l, pass);
					session.setAttribute("session", utilisateur);
					request.setAttribute("succes", "Bienvenu Mr"+" "+ utilisateur.getNomCl() + "! Vous vous êtes bien authentifié");
					
					if(utilisateur != null) {
					List<Panier> listPanier =  panierDao.ListPanier(utilisateur.getId_client());
					request.setAttribute("listPanier", listPanier );
					
					double total1 = panierDao.total(utilisateur.getId_client());
			        request.setAttribute("total", total1 );
			        
			        int totalProd = panierDao.totalProd(utilisateur.getId_client());
			        request.setAttribute("total1", totalProd );
			        
					}
					
				
					request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);
				
				}else {
					exceptionContent = "login / mdp incorrect";
					throw new Exception(exceptionContent);
				}
			}catch (Exception e) {
				request.setAttribute("erreur", exceptionContent);	
				request.getRequestDispatcher("WEB-INF/Login-cl.jsp").forward(request, response);
			
			}
}
		
		if(request.getServletPath().equals("/ajout_produit")) {
			try {
				int numPro = Integer.valueOf(request.getParameter("numPro"));
				String nomPro = request.getParameter("nomPro");
				float prixPro = Float.valueOf(request.getParameter("prixPro"));
				String catPro = request.getParameter("catPro");
				int promotion = Integer.valueOf(request.getParameter("promotion"));
				String desProd = request.getParameter("desProd");	
				String image = request.getParameter("image");
				
				
				Produit nouveauProduit = new Produit(numPro,nomPro,prixPro,  catPro,promotion , desProd, image);
				produitDao.addProd(nouveauProduit);
			
				List<Produit> listProAd =  produitDao.prodList();
				request.setAttribute("listProAd", listProAd );

				
			} catch (Exception e) {
				 e.printStackTrace();
		}
		
			request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);
		}

			
		
		
		if(request.getServletPath().equals("/edit_produit")) {
			try {
				
				int numPro = Integer.valueOf(request.getParameter("numPro"));
				String nomPro = request.getParameter("nomPro");
				float prixPro = Float.valueOf(request.getParameter("prixPro"));
				String catPro = request.getParameter("catPro");
				int promotion = Integer.valueOf(request.getParameter("promotion"));
				String desProd = request.getParameter("desProd");	
				String image = request.getParameter("image");		
				int id_prod =Integer.parseInt(request.getParameter("id_prod"));

				
				Produit p1 =new Produit(id_prod,numPro,nomPro,prixPro,image,promotion,desProd,catPro);
				
				produitDao.updateProd(p1);
			    
				
				List<Produit> listProAd =  produitDao.prodList();
				request.setAttribute("listProAd", listProAd );

				
			} catch (Exception e) {
				 e.printStackTrace();
		}
		
			request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);
	    }
	
		if(request.getServletPath().equals("/edit_commande")) {
			try {
				
				int id_client = Integer.valueOf(request.getParameter("id_client"));
				String dateCmd = request.getParameter("dateCmd");
				int numPro = Integer.valueOf(request.getParameter("numPro")); 
				int id_cmd = Integer.valueOf(request.getParameter("id_cmd"));

				commandeDao.ModifierCmd(id_cmd,id_client, dateCmd, numPro );		
				List<Commande> listCmd =  commandeDao.CommandeList();
				request.setAttribute("listCmd", listCmd );
	
			} catch (Exception e) {
				 e.printStackTrace();
				 System.out.println("erreur servlet");
		}
		
			request.getRequestDispatcher("WEB-INF/CommandeAd.jsp").forward(request, response);
	    }
	
		if(request.getServletPath().equals("/edit_client")) {
			try {
				
				int id_client = Integer.valueOf(request.getParameter("id_client"));
				String nomCl = request.getParameter("nomCl");
             	String prenomCl = request.getParameter("prenomCl");
             	String emailCl = request.getParameter("emailCl");
             	String mdpCl = request.getParameter("mdpCl");
             	String adrCl = request.getParameter("adrCl");
				

				clientDao.ModifierClient(id_client,nomCl,prenomCl,emailCl,mdpCl,adrCl);		
				
				List<Client> listClient =  clientDao.ClientList();
				request.setAttribute("listClient", listClient );
	
			} catch (Exception e) {
				 e.printStackTrace();
				 System.out.println("erreur servlet");
		}
		
			request.getRequestDispatcher("WEB-INF/ClientAd.jsp").forward(request, response);
	    }
	
		
		
		if(request.getServletPath().equals("/ChercherProduit")) {
			try{
				String nomPro = request.getParameter("nomPro");
                 
				List<Produit> produit =  produitDao.ChercherProduit(nomPro);		
				request.setAttribute("listProAd", produit);
								
			}
			catch (Exception e) {
				e.printStackTrace();
				
			}
			request.getRequestDispatcher("WEB-INF/table.jsp").forward(request, response);

		}
		
		if(request.getServletPath().equals("/ChercherCommande")) {
			try{
				int id_cmd = Integer.parseInt(request.getParameter("id_cmd1"));
                 
				List<Commande> commande =  commandeDao.ChercherCommnade(id_cmd);		
				request.setAttribute("listCmd", commande);
								
			}
			catch (Exception e) {
				e.printStackTrace();
				
			}
			request.getRequestDispatcher("WEB-INF/CommandeAd.jsp").forward(request, response);

		}
		
		if(request.getServletPath().equals("/ChercherProduitClient")) {
			try{
				String nomPro = request.getParameter("nomPro");
                 
				List<Produit> produit =  produitDao.ChercherProduit(nomPro);		
				request.setAttribute("listProAd", produit);
								
			}
			catch (Exception e) {
				e.printStackTrace();
				
			}
			request.getRequestDispatcher("WEB-INF/ChercherProdClient.jsp").forward(request, response);
			
			

		}
		
if(request.getServletPath().equals("/ajout_Commande")) {
 
			
			Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
			
			if(utilisateurConnecte != null) {
			List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
			request.setAttribute("listPanier", listPanier );
					
			
    
	        Panier panier = (Panier) panierDao.getPanierClient(utilisateurConnecte.getId_client());
	          
	        Date date = Calendar.getInstance().getTime();  
	        DateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss");  
	        String dateCmd = dateFormat.format(date);
	        request.setAttribute("dateCmd", dateCmd );
	        double total1 = panierDao.total(utilisateurConnecte.getId_client());
	        String adrCl = request.getParameter("adrCl");
	        String ville = request.getParameter("ville");
	        String telCl = request.getParameter("telCl");
	        String emailCl = request.getParameter("emailCl");

	        Commande newcommande = new Commande(utilisateurConnecte.getId_client(),dateCmd,utilisateurConnecte.getNomCl(),utilisateurConnecte.getPrenomCl(),panier.getNumPro(),panier.getNomPro(),adrCl,ville,telCl,emailCl,total1,panier.getPrixPro());
	        commandeDao.addCommande(newcommande);
	        
	        commandeDao.deleteCmd(newcommande.getId_cmd());
	        panierDao.deletePanier(panier.getid_prod(),utilisateurConnecte.getId_client());
	        request.setAttribute("succes", "Votre Commande de '"+ newcommande.getNomPro() + "' a été bien placée");
	        total1 = panierDao.total(utilisateurConnecte.getId_client());
	        request.setAttribute("total", total1 );
	        
	        int totalProd = panierDao.totalProd(utilisateurConnecte.getId_client());
	        request.setAttribute("total1", totalProd );
			}

			request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);

}


if(request.getServletPath().equals("/creecompte")) {
	try {
	
		
		
		String nomCl = request.getParameter("nomCl");
		String prenomCl = request.getParameter("prenomCl");
		String emailCl = request.getParameter("emailCl");
		String mdpCl = request.getParameter("mdpCl");
		String adrCl = request.getParameter("adrCl");
		

		Client client = new Client(nomCl,prenomCl ,emailCl ,mdpCl,adrCl);		
		clientDao.addCl(client); 
		
		
		Client client2 = clientDao.getClient1(nomCl, mdpCl);
		session = request.getSession();
		session.setAttribute("session", client2);
		request.setAttribute("succes", "Bienvenue "+ client2.getNomCl() + "! Vous vous êtes bien authentifié");
		
		Client utilisateurConnecte = (Client) request.getSession().getAttribute("session");
		
		if(utilisateurConnecte != null) {
		List<Panier> listPanier =  panierDao.ListPanier(utilisateurConnecte.getId_client());
		request.setAttribute("listPanier", listPanier );
		}
		request.getRequestDispatcher("WEB-INF/index.jsp").forward(request, response);

	} catch (Exception e) {
		request.setAttribute("erreur", "Une erreur est survenue. Veuillez verifier que vous avez bien saisi les shamps du formulaire ");	
		request.getRequestDispatcher("WEB-INF/senregistrer.jsp").forward(request, response);
	} 
}




	}
}




