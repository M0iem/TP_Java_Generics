package metier;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {

        MetierProduitImpl metier = new MetierProduitImpl();
        Scanner sc = new Scanner(System.in);
        int choix;
        // Pré-remplir la liste avec des produits
        metier.add(new Produit(1, "Ordinateur", "HP", 4500.0, "Ordinateur portable HP", 10));
        metier.add(new Produit(2, "Téléphone", "Samsung", 2500.0, "Smartphone Samsung", 15));
        metier.add(new Produit(3, "Casque", "Sony", 500.0, "Casque audio Sony", 20));

        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Afficher la liste des produits");
            System.out.println("2. Rechercher un produit par ID");
            System.out.println("3. Ajouter un produit");
            System.out.println("4. Supprimer un produit par ID");
            System.out.println("5. Quitter");
            System.out.print("Votre choix: ");
            choix = sc.nextInt();
            sc.nextLine(); // Pour consommer le retour à la ligne

            switch (choix) {
                case 1:
                    for (Produit p : metier.getAll()) {
                        System.out.println(p);
                    }
                    break;
                case 2:
                    System.out.print("Entrer l'ID du produit: ");
                    long idRecherche = sc.nextLong();
                    Produit p = metier.findById(idRecherche);
                    if (p != null) System.out.println(p);
                    else System.out.println("Produit non trouvé !");
                    break;
                case 3:
                    System.out.print("ID: ");
                    long id = sc.nextLong();
                    sc.nextLine();
                    System.out.print("Nom: ");
                    String nom = sc.nextLine();
                    System.out.print("Marque: ");
                    String marque = sc.nextLine();
                    System.out.print("Prix: ");
                    double prix = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Description: ");
                    String desc = sc.nextLine();
                    System.out.print("Stock: ");
                    int stock = sc.nextInt();
                    metier.add(new Produit(id, nom, marque, prix, desc, stock));
                    System.out.println("Produit ajouté !");
                    break;
                case 4:
                    System.out.print("ID du produit à supprimer: ");
                    long idSupp = sc.nextLong();
                    metier.delete(idSupp);
                    System.out.println("Produit supprimé si existant.");
                    break;
                case 5:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide !");
            }
        } while (choix != 5);

        sc.close();
    }

}
