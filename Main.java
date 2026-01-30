import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        //Config des equipes , 3 types pour chaque équipe 
        List<Pokemon> equipeA = new ArrayList<>();
        // Sacha (Équipe A) commence avec son équipe complète
        equipeA.add(new PokemonFeu("Salameche", 50, 20)); 
        equipeA.add(new PokemonEau("Carapuce", 50, 20));
        equipeA.add(new PokemonPlante("Bulbizarre", 50, 20));
        
        List<Pokemon> equipeB = new ArrayList<>();
        // Adversaire (Équipe B) avec des adversaires variés
        equipeB.add(new PokemonEau("Stari", 50, 15));
        equipeB.add(new PokemonPlante("Mystherbe", 50, 15));
        equipeB.add(new PokemonFeu("Goupix", 50, 15));

        System.out.println("Debut du tournois");

        
        // Le combat continue tant qu'il reste au moins un survivant dans CHAQUE camp
        while (equipeA.stream().anyMatch(p -> !p.isDead()) && 
               equipeB.stream().anyMatch(p -> !p.isDead())) {

            //On récupère le premier Pokémon encore apte au combat dans chaque liste
            Pokemon p1 = equipeA.stream().filter(p -> !p.isDead()).findFirst().orElse(null);
            Pokemon p2 = equipeB.stream().filter(p -> !p.isDead()).findFirst().orElse(null);

            if (p1 != null && p2 != null) {
                // Combat entre les deux Pokémon actifs
                p1.attaquer(p2);
                
                // On vérifie si p2 est toujours en vie avant la riposte
                if (!p2.isDead()) {
                    p2.attaquer(p1);
                } else {
                    System.out.println("->" + p2.nom + " est K.O. ! Le camp B doit envoyer le suivant.");
                }

                if (p1.isDead()) {
                    System.out.println("->" + p1.nom + " est K.O. ! Le camp A doit envoyer le suivant.");
                }
            }
        }

         System.out.println("\n");
        
        //vérifie quel camp possède encore des survivants
        if (equipeA.stream().anyMatch(p -> !p.isDead())) {
            System.out.println("VICTOIRE FINALE DE L'ÉQUIPE A !");
        } else {
            System.out.println("VICTOIRE FINALE DE L'ÉQUIPE B !");
        }
        
        System.out.println("");

        //le bilan détaillé
        System.out.println("\nÉtat final de l'équipe :");
        equipeA.forEach(System.out::println);
        equipeB.forEach(System.out::println);
    }
}