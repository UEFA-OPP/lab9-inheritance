public final class Rogue extends Character {
    public Rogue(String name) {
        super(name);
        this.hp = 100;
        this.mp = 40;
    }

    public void sneakAttack(Character target) {
        target.hp -= 50; // Rogue 50 damage өгнө
        System.out.println(getName() + " sneak attacks!");
    }
}