public class PokemonFeu extends Pokemon {
    public PokemonFeu(String nom, int hp, int atk) { super(nom, hp, atk); }

    @Override
    public String getType() { return "FEU"; }


    @Override
    public void subirAttaque(int degatsBase, String typeAttaquant) {
        double mult = 1.0;
        //Table des forces et faiblesses
        if (typeAttaquant.equals("EAU")) mult = 2.0; 
        if (typeAttaquant.equals("PLANTE") || typeAttaquant.equals("FEU")) mult = 0.5;

        int degatsFinaux = (int)(degatsBase * mult);
        this.hp -= degatsFinaux;
        System.out.println("C'est " + (mult > 1 ? "super efficace !" : "pas très efficace..."));
        System.out.println(this.nom + " perd " + degatsFinaux + " HP.");
    }
}