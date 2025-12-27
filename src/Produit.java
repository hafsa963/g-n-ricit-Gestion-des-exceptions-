import java.util.List;

public class Produit {

    private long id;
    private String nom;
    private String marque;
    private double prix;
    private String description;
    private double nombre_en_stock;


    @Override
    public String toString() {
        return "Produit{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", marque='" + marque + '\'' +
                ", prix=" + prix +
                ", description='" + description + '\'' +
                ", nombre_en_stock=" + nombre_en_stock +
                '}';
    }

    public Produit(long id, String nom, String marque, double prix, String description, double nombre_en_stock) {
        this.id = id;
        this.nom = nom;
        this.marque = marque;
        this.prix = prix;
        this.description = description;
        this.nombre_en_stock = nombre_en_stock;
    }

    public long getId() {
        return id;
    }



}
