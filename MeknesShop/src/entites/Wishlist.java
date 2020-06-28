package entites;

public class Wishlist {


		private int id_wish;
		private int id_client;
		private int id_prod;
		private int numPro;
		private String nomPro;
		private double prixPro;
		private int promotion ;
		private String image;
		private double total;
		private boolean typeLiv;
		
		
		
		public int getId_wish() {
			return id_wish;
		}
		public void setId_wish(int id_panier) {
			this.id_wish = id_panier;
		}
		public int getid_client() {
			return id_client;
		}
		public void setid_client(int id_client) {
			this.id_client = id_client;
		}
		public int getid_prod() {
			return id_prod;
		}
		public void setid_prod(int id_prod) {
			this.id_prod = id_prod;
		}
		public int getNumPro() {
			return numPro;
		}
		public void setNumPro(int numPro) {
			this.numPro = numPro;
		}
		public String getNomPro() {
			return nomPro;
		}
		public void setNomPro(String nomPro) {
			this.nomPro = nomPro;
		}
		public double getPrixPro() {
			return prixPro;
		}
		public void setPrixPro(double prixPro) {
			this.prixPro = prixPro;
		}
		public int getPromotion() {
			return promotion;
		}
		public void setPromotion(int promotion) {
			this.promotion = promotion;
		}
		public String getImage() {
			return image;
		}
		public void setImage(String image) {
			this.image = image;
		}
		public double getTotal() {
			return total;
		}
		public void setTotal(double total) {
			this.total = total;
		}
		public boolean isTypeLiv() {
			return typeLiv;
		}
		public void setTypeLiv(boolean typeLiv) {
			this.typeLiv = typeLiv;
		}
		
		
		public Wishlist(int id_wish,int id_client,int id_prod, int numPro, String nomPro, double prixPro, int promotion, String image) {
			super();
			
			this.id_wish = id_wish;
			this.id_client = id_client;
			this.id_prod = id_prod;
			this.numPro = numPro;
			this.nomPro = nomPro;
			this.prixPro = prixPro;
			this.promotion = promotion;
			this.image = image;
		}
		
		public Wishlist( int id_client,int id_prod, int numPro, String nomPro, double prixPro, int promotion, String image) {
			super();
			this.id_client = id_client;
			this.id_prod = id_prod;
			this.numPro = numPro;
			this.nomPro = nomPro;
			this.prixPro = prixPro;
			this.promotion = promotion;
			this.image = image;
			
		}
		
		public Wishlist() {
			super();
			// TODO Auto-generated constructor stub
		}
		@Override
		public String toString() {
			return "Wishlist [id_wish=" + id_wish + ", id_client=" + id_client + ", id_prod=" + id_prod + ", numPro="
					+ numPro + ", nomPro=" + nomPro + ", prixPro=" + prixPro + ", promotion=" + promotion + ", image="
					+ image + ", total=" + total + ", typeLiv=" + typeLiv + "]";
		}

		
		

	}


