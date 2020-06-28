package entites;

import java.util.Date;

public class Commande {
	private int id_cmd;
	private int id_client;
	private String dateCmd;
	private String nomCl;
	private String prenomCl;
	private int numPro;
	private String nomPro;  
	private String adrCl;
	private String ville;
	private String telCl;
	private String emailCl; 
	private double total;
	private double prixPro;
	public int getId_cmd() {
		return id_cmd;
	}
	public void setId_cmd(int id_cmd) {
		this.id_cmd = id_cmd;
	}
	public int getId_client() {
		return id_client;
	}
	public void setId_client(int id_client) {
		this.id_client = id_client;
	}
	public String getDateCmd() {
		return dateCmd;
	}
	public void setDateCmd(String dateCmd) {
		this.dateCmd = dateCmd;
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
	public String getAdrCl() {
		return adrCl;
	}
	public void setAdrCl(String adrCl) {
		this.adrCl = adrCl;
	}
	public String getVille() {
		return ville;
	}
	public void setVille(String ville) {
		this.ville = ville;
	}
	public String getTelCl() {
		return telCl;
	}
	public void setTelCl(String telCl) {
		this.telCl = telCl;
	}
	public String getEmailCl() {
		return emailCl;
	}
	public void setEmailCl(String emailCl) {
		this.emailCl = emailCl;
	}
	public double getTotal() {
		return total;
	}
	public void setTotal(double total) {
		this.total = total;
	}
	public double getPrixPro() {
		return prixPro;
	}
	public void setPrixPro(double prixPro) {
		this.prixPro = prixPro;
	}
	@Override
	public String toString() {
		return "Commande [id_cmd=" + id_cmd + ", id_client=" + id_client + ", dateCmd=" + dateCmd + ", nomCl=" + nomCl
				+ ", prenomCl=" + prenomCl + ", numPro=" + numPro + ", nomPro=" + nomPro + ", adrCl=" + adrCl
				+ ", ville=" + ville + ", telCl=" + telCl + ", emailCl=" + emailCl + ", total=" + total + ", prixPro="
				+ prixPro + "]";
	}
	public Commande(int id_cmd, int id_client, String dateCmd, String nomCl, String prenomCl, int numPro, String nomPro,
			String adrCl, String ville, String telCl, String emailCl, double total, double prixPro) {
		super();
		this.id_cmd = id_cmd;
		this.id_client = id_client;
		this.dateCmd = dateCmd;
		this.nomCl = nomCl;
		this.prenomCl = prenomCl;
		this.numPro = numPro;
		this.nomPro = nomPro;
		this.adrCl = adrCl;
		this.ville = ville;
		this.telCl = telCl;
		this.emailCl = emailCl;
		this.total = total;
		this.prixPro = prixPro;
	}
	
	 
	public Commande(  int id_client, String dateCmd, String nomCl, String prenomCl, int numPro, String nomPro,
			String adrCl, String ville, String telCl, String emailCl, double total, double prixPro) {
		super(); 
		this.id_client = id_client;
		this.dateCmd = dateCmd;
		this.nomCl = nomCl;
		this.prenomCl = prenomCl;
		this.numPro = numPro;
		this.nomPro = nomPro;
		this.adrCl = adrCl;
		this.ville = ville;
		this.telCl = telCl;
		this.emailCl = emailCl;
		this.total = total;
		this.prixPro = prixPro;
	}
	public Commande() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
	

}
