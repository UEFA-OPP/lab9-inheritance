public class Warrior extends Character {

    protected boolean shielded;

    public Warrior(String name) {
        super(name);
        this.hp = 150;
         this.maxHp = 150;
        shielded = false;
    }

    public void shieldBash() {
        shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (shielded) {
            shielded = false;
             super.takeDamage(amount / 2);
        } else {
            super.takeDamage(amount);
        }
    }
}
