package entites;

public class Client {

	private int id_client;
	private String nomCl;
	private String	prenomCl;
	private String	mdpCl;
	private String  emailCl;
	private String	adrCl;
	
	
	
	
	
	
	public String getEmailCl() {
		return emailCl;
	}
	public void setEmailCl(String emailCl) {
		this.emailCl = emailCl;;
	}
	public int getId_client() {
		return id_client;
	}
	public void setId_client(int id_client) {
		this.id_client = id_client;
	}
	public String getNomCl() {
		return nomCl;
	}
	public void setNomCl(String nomCl) {
		this.nomCl = nomCl;
	}
	public String getPrenomCl() {
		return prenomCl;
	}
	public void setPrenomCl(String prenomCl) {
		this.prenomCl = prenomCl;
	}
	public String getMdpCl() {
		return mdpCl;
	}
	public void setMdpCl(String mdpCl) {
		this.mdpCl = mdpCl;
	}
	public String getAdrCl() {
		return adrCl;
	}
	public void setAdrCl(String adrCl) {
		this.adrCl = adrCl;
	}
	public Client() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Client(  String nomCl, String prenomCl, String emailCl, String mdpCl,String adrCl) {
		super();
		this.nomCl = nomCl;
		this.prenomCl = prenomCl;
		this.emailCl = emailCl;
		this.mdpCl = mdpCl;
		this.adrCl = adrCl;
	}
	public Client( int id_client,String nomCl, String prenomCl,String emailCl, String mdpCl, String adrCl) {

		super();
		this.id_client = id_client;
		this.nomCl = nomCl;
		this.prenomCl = prenomCl;
		this.emailCl = emailCl;
		this.mdpCl = mdpCl;
		this.adrCl = adrCl;
		
	}
	
	
}
