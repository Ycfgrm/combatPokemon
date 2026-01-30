public abstract class Pokemon {
    protected String nom;
    protected int hp;
    protected int atk;

    public Pokemon(String nom, int hp, int atk) {
        this.nom = nom;
        this.hp = hp;
        this.atk = atk;
    }

    public boolean isDead() {
        return this.hp <= 0;
    }

    // Cette méthode sera différente pour chaque classe (Feu, Eau, Plante)
    public abstract String getType();

    public void attaquer(Pokemon cible) {
        System.out.println(this.nom + " attaque " + cible.nom);
        // On laisse la cible calculer combien elle doit perdre selon son type
        cible.subirAttaque(this.atk, this.getType());
    }

    public abstract void subirAttaque(int degatsBase, String typeAttaquant);

    @Override
    public String toString() {
        return this.nom + " [" + getType() + "] - HP: " + (hp > 0 ? hp : 0);
    }
}