public class Mage extends Character {

    public Mage(String name) {
        super(name);
        this.hp = 80;
        this.maxHp = 80;
        this.mp = 120;
        this.maxMp = 120;
    }

    public int castSpell() {
        if (this.mp >= 10) {
            this.mp -= 10;
            return 30;
        }
        return 0;
    }
}
