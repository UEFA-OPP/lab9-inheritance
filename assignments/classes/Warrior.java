public class Warrior extends Character {
    // Дараагийн довтолгоог хаах эсэхийг хадгалах flag
    protected boolean isShielded = false;

    public Warrior(String name) {
        super(name);
        this.hp = 150; // Тест дээр 150 гэж заасан
        this.mp = 20;
    }

    public void shieldBash() {
        this.isShielded = true; // Бамбайгаа өргөлөө!
        System.out.println(getName() + " prepares to block!");
    }

    @Override
    public void takeDamage(int amount) {
        if (isShielded) {
            super.takeDamage(amount / 2); // Хохирлыг таллана
            isShielded = false; // Нэг удаа ашиглаад reset болно
        } else {
            super.takeDamage(amount);
        }
    }
}