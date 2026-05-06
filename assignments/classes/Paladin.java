public class Paladin extends Warrior {
    public Paladin(String name) {
        super(name);
        this.hp = 180; // Тест Paladin-ийг 180 HP-тэй байхыг шаардаж байна
    }

    public void heal(int amount) {
        this.hp += amount;
        if (this.hp > 180) {
            this.hp = 180; // Max HP нь 180
        }
        System.out.println(getName() + " heals!");
    }
}