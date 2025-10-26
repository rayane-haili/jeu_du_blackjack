package blackjack.modele;
import java.util.*;
import blackjack.vue.GraphicLauncher;
import blackjack.vue.Gui;


/**
 * Classe principale qui sert de point d'entrée au programme.
 * Elle permet à l'utilisateur de choisir entre lancer une version console ou la version graphique
 * de l'application via la console.
 */

public class MainClass {
     /**
     * Méthode principale (main) qui est exécutée au démarrage du programme.
     * Elle affiche un menu dans la console pour choisir entre les versions console et graphique,
     * puis instancie et affiche la fenêtre correspondante.
     *
     * @param args les arguments passés au programme (non utilisés ici)
     */

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        String choice ;
        // Boucle tant que l'utilisateur n'a pas donné un choix valide
        do {
            System.out.println("Choisissez une version à exécuter :");
            System.out.println("1. Version console");
            System.out.println("2. Version graphique");

            
            choice = scanner.nextLine();

            // Vérification du choix de l'utilisateur
            if ("1".equals(choice)) {
                System.out.println("Vous avez choisi la version console.");
                GameLauncher.main(args);
                break;
                
            } else if ("2".equals(choice)) {
                System.out.println("Vous avez choisi la version graphique.");
                //GraphicLauncher.main(args);   //pas encore définie
                Gui.main(args);
                break;
                
            } else {
                System.out.println("Choix invalide. Veuillez entrer 1 pour la version console ou 2 pour interface graphique.");
            }
        } while(true);

        scanner.close();
    }
       
        
    
}