

public class Warrior extends Character {
    protected boolean shielded;

    public Warrior(String name) {
        super(name); // Эцэг классын constructor-ыг заавал эхэнд дуудна
        this.hp = 150;
        this.maxHp = 150;
        this.shielded = false;
    }

    public void shieldBash() {
        this.shielded = true;
    }

    @Override
    public void takeDamage(int amount) {
        if (this.shielded) {
            // Хамгаалалт идэвхтэй үед damage-ийг 50% бууруулна
            int reducedDamage = amount / 2;
            super.takeDamage(reducedDamage);
            this.shielded = false; // Хамгаалалт нэг удаа ашиглагдаад идэвхгүй болно
        } else {
            super.takeDamage(amount);
        }
    }
}