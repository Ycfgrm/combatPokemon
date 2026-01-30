public class PokemonPlante extends Pokemon {
    public PokemonPlante(String nom, int hp, int atk) { super(nom, hp, atk); }

    @Override
    public String getType() { return "PLANTE"; }

    @Override
    public void subirAttaque(int degatsBase, String typeAttaquant) {
        double mult = 1.0;
        if (typeAttaquant.equals("FEU")) mult = 2.0;
        if (typeAttaquant.equals("EAU") || typeAttaquant.equals("PLANTE")) mult = 0.5;

        int degatsFinaux = (int)(degatsBase * mult);
        this.hp -= degatsFinaux;
        System.out.println(this.nom + " perd " + degatsFinaux + " HP.");
    }
}