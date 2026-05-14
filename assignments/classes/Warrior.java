

public class Warrior extends Character {
    protected boolean shielded = false;

    public Warrior(String name) {
        super(name); // Эцэг классын конструкторыг дуудна
        this.hp = 150;
        this.maxHp = 150;
    }

    public void shieldBash() {
        this.shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (shielded) {
            // Бамбайтай бол хохирлыг хагаслаад бамбайг идэвхгүй болгоно
            super.takeDamage(amount / 2);
            this.shielded = false;
        } else {
            super.takeDamage(amount);
        }
    }
}