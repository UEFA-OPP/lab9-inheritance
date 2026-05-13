

public class Warrior extends Character {
    protected boolean shielded;

    public Warrior(String name) {
        super(name); // Эцэг классын constructor-ыг заавал эхэлж дуудна
        this.hp = 150;
        this.maxHp = 150;
        this.shielded = false;
    }

    public void shieldBash() {
        this.shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (shielded) {
            // Бамбайтай бол хохирлыг 50% бууруулна
            super.takeDamage(amount / 2);
            this.shielded = false; // Хамгаалалт нэг удаа ажиллаад идэвхгүй болно
        } else {
            super.takeDamage(amount);
        }
    }
}