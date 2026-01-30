public class PokemonEau extends Pokemon {
    public PokemonEau(String nom, int hp, int atk) { super(nom, hp, atk); }

    @Override
    public String getType() { return "EAU"; }

    @Override
    public void subirAttaque(int degatsBase, String typeAttaquant) {
        double mult = 1.0;
        if (typeAttaquant.equals("PLANTE")) mult = 2.0;
        if (typeAttaquant.equals("FEU") || typeAttaquant.equals("EAU")) mult = 0.5;

        int degatsFinaux = (int)(degatsBase * mult);
        this.hp -= degatsFinaux;
        System.out.println(this.nom + " perd " + degatsFinaux + " HP.");
    }
}