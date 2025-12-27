package interpka.classes;

import interpka.interfaces.Vendableparkilogramme;

public class Primeurs extends article implements Vendableparkilogramme{
    private double  qteStock;

    public Primeurs(int    idArticle, double  prixAchat,double  prixVente, String  désignation,String  fournisseur,double qteStock) {
        super(idArticle, prixAchat,prixVente, désignation, fournisseur);
        this.qteStock = qteStock;
    }
    public double getQteStock() {
        return qteStock;
    }
    public void setQteStock(double qteStock) {
        this.qteStock = qteStock;
    }
    public void remplirStock(int quantite) {
        qteStock += quantite;
    }
    @Override
    public double vendre(double poids) {
        if(poids<=qteStock){
            qteStock-=poids;
            return poids*getPrixVente();
        }
        return 0;
        }
    @Override
    public void description(){
        System.out.println("|Primeurs           :"+getDesignation()+
                           "|Quantité en stock  :"+qteStock+
                           "|prix de veute      :"+getPrixVente()
        );
    }

}
