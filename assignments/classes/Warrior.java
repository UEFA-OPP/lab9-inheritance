

public class Warrior extends Character {
    protected boolean shielded = false;

    public Warrior(String name) {
        super(name); // Эцэг классын constructor-ийг дуудна
        this.hp = 150;
        this.maxHp = 150;
    }

    public void shieldBash() {
        this.shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (this.shielded) {
            // Бамбайтай бол хохирлыг 2 дахин багасгаж, бамбайг идэвхгүй болгоно
            super.takeDamage(amount / 2);
            this.shielded = false;
        } else {
            // Бамбайгүй бол хэвийн хохирол авна
            super.takeDamage(amount);
        }
    }
}