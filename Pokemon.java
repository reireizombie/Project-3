public class Pokemon {
    String name;
    int weight;
    int height;
    int HP;
    int attack;

    public Pokemon(String name, int weight, int height, int HP, int attack){
        this.name = name;
        this.weight = weight;
        this.height = height;
        this.HP = HP;
        this.attack = attack;
    }

    public String getName() {
        return name;
    }

    public int getWeight() {
        return weight;
    }

    public int getHeight() {
        return height;
    }

    public int getHP() {
        return HP;
    }

    public int getAttack() {
        return attack;
    }
}