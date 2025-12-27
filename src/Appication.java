import java.util.Scanner;

public class Appication {
    public static void main(String[] args) {


        //Produit produit = new Produit(6659348,"MR YETZY","iphone 18",16668.12,"moutard",333);

        MetierProduitImpl mp = new MetierProduitImpl();
        Scanner sc = new Scanner(System.in);
        int option;


        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par id");
            System.out.println("3. Ajouter un nouveau produit");
            System.out.println("4. Supprimer un produit par id");
            System.out.println("5. Quitter");
            System.out.print("Votre choix : ");
            option = sc.nextInt();

            switch (option) {
                case 1:
                    mp.getAll().forEach(System.out::println);
                    break;

                case 2:
                    System.out.print("Entrer l'id du produit : ");
                    long idRecherche = sc.nextLong();
                    Produit p = mp.findById(idRecherche);
                    if (p != null) {
                        System.out.println(p);
                    } else {
                        System.out.println("Produit introuvable !");
                    }
                    break;

                case 3:
                    System.out.print("Id : ");
                    long id = sc.nextLong();
                    sc.nextLine();

                    System.out.print("Nom : ");
                    String nom = sc.nextLine();

                    System.out.print("Marque : ");
                    String marque = sc.nextLine();

                    System.out.print("Prix : ");
                    double prix = sc.nextDouble();
                    sc.nextLine();

                    System.out.print("Description : ");
                    String desc = sc.nextLine();

                    System.out.print("Stock : ");
                    int stock = sc.nextInt();

                    mp.add(new Produit(id, nom, marque, prix, desc, stock));
                    System.out.println("Produit ajouté avec succès !");
                    break;

                case 4:
                    System.out.print("Entrer l'id du produit à supprimer : ");
                    long idSup = sc.nextLong();
                    mp.delete(idSup);
                    System.out.println("Produit supprimé (si existant).");
                    break;

                case 5:
                    System.out.println("Fin du programme.");
                    break;

                default:
                    System.out.println("Choix invalide !");
            }

        } while (option != 5);

        sc.close();
    }

}
