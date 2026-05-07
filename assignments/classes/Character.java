

public class Character {
    // 1. Талбарууд: protected учир хүүхэд классууд шууд хандаж чадна
    protected String name;
    protected int hp;
    protected int maxHp;
    protected int mp;
    protected int maxMp;

    // 2. Constructor: Баатрын нэрийг авч, анхны утгуудыг онооно
    public Character(String name) {
        this.name = name;
        this.hp = 100;
        this.maxHp = 100;
        this.mp = 50;
        this.maxMp = 50;
    }

    // 3. Getter-үүд: Бусад газраас мэдээлэл харахад хэрэгтэй
    public String getName() { return name; }
    public int getHp() { return hp; }
    public int getMp() { return mp; }

    // 4. takeDamage: Хохирол авах нийтлэг логик
    public void takeDamage(int amount) {
        this.hp -= amount;
        if (this.hp < 0) {
            this.hp = 0; // HP 0-ээс доош орох ёсгүй
        }
    }

    // 5. toString: Баатрын төлөв байдлыг текстээр харуулах
    @Override
    public String toString() {
        return "⚔️ [" + name + "] [HP: " + hp + "/" + maxHp + ", MP: " + mp + "/" + maxMp + "]";
    }
}