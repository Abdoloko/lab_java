package interpka.classes;

public class Magasin {
  private String fournisseur;
  private String  designation;
  private Electroménagers[] prod_art_tro = new Electroménagers[100];
  private Primeurs[] prod_art_pre = new Primeurs[100];
  private double revenus;
  private double depenses;
  public Magasin(String fournisseur, String designation, Electroménagers[] prod_art_tro, Primeurs[] prod_art_pre, double revenus, double depenses) {
    this.fournisseur = fournisseur;
    this.designation = designation;
    this.prod_art_tro = prod_art_tro;
    this.prod_art_pre = prod_art_pre;
    this.revenus = revenus;
    this.depenses = depenses;
}
  public String getFournisseur() {
    return fournisseur;
  }
  public void setFournisseur(String fournisseur) {
    this.fournisseur = fournisseur;
  }
  public String getDesignation() {
    return designation;
  }
  public void setDesignation(String designation) {
    this.designation = designation;
  }
  public Electroménagers[] getProd_art_tro() {
    return prod_art_tro;
  }
  public void setProd_art_tro(Electroménagers[] prod_art_tro) {
    this.prod_art_tro = prod_art_tro;
  }
  public Primeurs[] getProd_art_pre() {
    return prod_art_pre;
  }
  public void setProd_art_pre(Primeurs[] prod_art_pre) {
    this.prod_art_pre = prod_art_pre;
  }
  public double getRevenus() {
    return revenus;
  }
  public void setRevenus(double revenus) {
    this.revenus = revenus;
  }
  public double getDepenses() {
    return depenses;
  }
  public void setDepenses(double depenses) {
    this.depenses = depenses;
  }
  public double calctauxRend(){
    if (revenus==0) return 0 ;
    return (revenus-depenses)/depenses;
  }
  public void description(){
    System.out.println("\n||la magasin    : "+designation+
                       "\n||la revenue    : "+revenus+
                       "\n||le fourniseur : "+fournisseur+   
                       "\n||Dépenses      : "+ depenses
  );
       
    System.out.println("\nProduits Electroménagers:");
    for (Electroménagers e : prod_art_tro) {
        if (e != null) {
            System.out.println("Nom: " + e.getDesignation() + "\nPrix: " + e.getPrixVente()+"DH"+"\nfourniseure: " + e.getFournisseur());
            
        }
    }

    System.out.println("\nProduits Primeurs:");
    for (Primeurs p : prod_art_pre) {
        if (p != null) {
            System.out.println("Nom: " + p.getDesignation() + "\nPrix: " + p.getPrixVente()+"DH"+"\nfourniseure: " + p.getFournisseur());
           
        }
    }
}
  }

