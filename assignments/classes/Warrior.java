public class Warrior extends Character {

    protected boolean shielded = false;

    public Warrior(String name) {
        super(name);
        this.hp = 150;
        this.maxHp = 150;
    }

    public void shieldBash() {
        shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (shielded) {
            super.takeDamage(amount / 2);
            shielded = false;
        } else {
            super.takeDamage(amount);
        }
    }
}