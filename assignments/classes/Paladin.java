// ─────── 🟡 Stretch (30 оноо) ───────
// Paladin extends Warrior — 2 түвшний inheritance

public class Paladin extends Warrior {

    public Paladin(String name) {
        super(name);
        this.hp = 180;
        this.maxHp = 180;
    }

    public void heal(int amount) {
        if (amount > 0) {
            this.hp = Math.min(maxHp, hp + amount);
        }
    }
}
