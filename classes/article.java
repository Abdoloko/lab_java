package interpka.classes;

public class article {
    private int     idArticle;
    private double  prixAchat;
    private double  prixVente;
    private String  designation;
    private String  fournisseur;

public article(int idArticle2, double prixAchat2, double prixVente2, String designation2, String fournisseur2) {
      this.idArticle=idArticle2;
      this.prixAchat=prixAchat2;
      this.prixVente=prixVente2;
      this.designation=designation2;
      this.fournisseur=fournisseur2;
    }

public double  calctauxRend(){
 if (prixAchat == 0) return 0;
  return (prixVente - prixAchat)/prixAchat;

}
public void  description(){
System.out.println("|nNom du produit     :"+designation+
                   "|Nom du fournisseur :"+fournisseur+
                   "| Prix de le produit:"+prixVente
);
}


public int getIdArticle() {
  return idArticle;
}

public void setIdArticle(int idArticle) {
  this.idArticle = idArticle;
}

public double getPrixAchat() {
  return prixAchat;
}

public void setPrixAchat(double prixAchat) {
  this.prixAchat = prixAchat;
}

public double getPrixVente() {
  return prixVente;
}

public void setPrixVente(double prixVente) {
  this.prixVente = prixVente;
}

public String getDesignation() {
  return designation;
}

public void setDesignation(String designation) {
  this.designation = designation;
}

public String getFournisseur() {
  return fournisseur;
}

public void setFournisseur(String fournisseur) {
  this.fournisseur = fournisseur;
}

}
