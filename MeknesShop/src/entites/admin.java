package entites;

public class admin {
	
	private int id_admin ;
	private String nomAd ;
	private String prenomAd;
	private String emailAd;
	private String mdpAd;
	
	

	public admin(int id_admin, String nomAd, String prenomAd, String emailAd, String mdpAd) {
		super();
		this.id_admin = id_admin;
		this.nomAd = nomAd;
		this.prenomAd = prenomAd;
		this.emailAd = emailAd;
		this.mdpAd = mdpAd;
	}
	
	public int getId_admin() {
		return id_admin;
	}
	public void setId_admin(int id_admin) {
		this.id_admin = id_admin;
	}
	public String getNomAd() {
		return nomAd;
	}
	public void setNomAd(String nomAd) {
		this.nomAd = nomAd;
	}
	public String getPrenomAd() {
		return prenomAd;
	}
	public void setPrenomAd(String prenomAd) {
		this.prenomAd = prenomAd;
	}
	public String getEmailAd() {
		return emailAd;
	}
	public void setEmailAd(String emailAd) {
		this.emailAd = emailAd;
	}
	public String getMdpAd() {
		return mdpAd;
	}
	public void setMdpAd(String mdpAd) {
		this.mdpAd = mdpAd;
	}
	public admin() {
		super();
		// TODO Auto-generated constructor stub
	}
}
