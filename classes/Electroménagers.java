package interpka.classes;

import interpka.interfaces.venduensolde;
import interpka.interfaces.vendreparpiece;
public class Electroménagers extends article implements venduensolde ,vendreparpiece {

    private double nbrePceStock =0.0;
    public Electroménagers(int idArticle2, double prixAchat2, double prixVente2, String désignation2,  String fournisseur2, double nbrePceStock) {
        super(idArticle2, prixAchat2, prixVente2, désignation2, fournisseur2);
        this.nbrePceStock=nbrePceStock;
    }  
    public double getNbrePceStock() {
        return nbrePceStock;
    }
    public void setNbrePceStock(double nbrePceStock) {
        this.nbrePceStock = nbrePceStock;
    }

     public void remplirStock(int quantite) {
        nbrePceStock += quantite;
    }
     @Override
     public double vendre(int quantite_chat) {
        if (quantite_chat <= nbrePceStock){
            nbrePceStock-=quantite_chat;
        return quantite_chat*getPrixVente();
        }
         return  0;
        
     }
    @Override
public void lancerSolde(double pourcentage) {
    double prixvente = getPrixVente();
    prixvente = prixvente - (prixvente * pourcentage / 100);
    setPrixVente(prixvente);
}

@Override
public void terminerSolde(double pourcentage) {
    double prixvente = getPrixVente();
    prixvente = prixvente + (prixvente * pourcentage / 100);
    setPrixVente(prixvente);
}
@Override
public void description() {
    System.out.println("Electroménagers            :"+getDesignation()+
                       "|Nombre de pièces en stock :"+nbrePceStock+
                       "|le pix de vente et        :"+getPrixVente()
    );
}
    
}