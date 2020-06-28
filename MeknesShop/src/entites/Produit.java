package entites;

public class Produit {
	private int	id_prod;
	private int	numPro;
	private String	nomPro;
	private float	prixPro;
	private String 	image;
	private int 	promotion;
	private String	desProd;
	private String	catPro;


	public Produit(int id_prod, int numPro, String nomPro, float prixPro, String image, int promotion, String desProd,
			String catPro) {
		super();
		this.id_prod = id_prod;
		this.numPro = numPro;
		this.nomPro = nomPro;
		this.prixPro = prixPro;
		this.image = image;
		this.promotion = promotion;
		this.desProd = desProd;
		this.catPro = catPro;
	}

	public Produit(int numPro, String nomPro, float prixPro, String catPro, int promotion, String desProd, String image
			) {
		super();
		this.numPro = numPro;
		this.nomPro = nomPro;
		this.prixPro = prixPro;
		this.catPro = catPro;
		this.promotion = promotion;
		this.desProd = desProd;
		this.image = image;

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
	public float getPrixPro() {
		return prixPro;
	}
	public void setPrixPro(float prixPro) {
		this.prixPro = prixPro;
	}
	public String getImage() {
		return image;
	}
	public void setImage(String image) {
		this.image = image;
	}
	public int getPromotion() {
		return promotion;
	}
	public void setPromotion(int promotion) {
		this.promotion = promotion;
	}
	public String getDesProd() {
		return desProd;
	}
	public void setDesProd(String desProd) {
		this.desProd = desProd;
	}
	public String getCatPro() {
		return catPro;
	}
	public void setCatPro(String catPro) {
		this.catPro = catPro;
	}
	public int getId_prod() {
		return id_prod;
	}
	public void setId_prod(int id_prod) {
		this.id_prod = id_prod;
	}

	public Produit() {
		super();
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "Produit [id_prod=" + id_prod + ", numPro=" + numPro + ", nomPro=" + nomPro + ", prixPro=" + prixPro
				+ ", image=" + image + ", promotion=" + promotion + ", desProd=" + desProd + ", catPro=" + catPro + "]";
	}


}
