public class Mage extends Character {
    public Mage(String name) {
        super(name);
        this.hp = 80;
        this.mp = 120;
    }

    public void castFireball(Character target) {
        if (this.mp >= 30) {
            this.mp -= 30;
            target.takeDamage(40); // 40 damage өгнө
        }
        System.out.println(getName() + " casts Fireball!");
    }
}