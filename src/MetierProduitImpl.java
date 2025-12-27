import java.util.ArrayList;
import java.util.List;

public class MetierProduitImpl  implements IMetier<Produit>{

     private List<Produit> produitlist = new ArrayList<>();

    @Override
    public void add(Produit produit) {

        produitlist.add(produit);
    }

    @Override
    public List<Produit> getAll() {
        return produitlist;
    }

    @Override
    public Produit findById(long id) {
       for(Produit p : produitlist){
       if (p.getId() == id){
           return p;
       }
       }
       return null;
    }

     @Override
    public void delete(long id) {
      produitlist.removeIf(p -> p.getId() == id);

    }



}
