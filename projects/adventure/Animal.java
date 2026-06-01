
public class Animal {

    private String name;
    private int mealsEaten;
    private int chanceDeath;
    private int damage;

    public Animal(String name, int mealsEaten, int chanceDeath, int damage) {
        this.name = name;
        this.mealsEaten = mealsEaten;
        this.chanceDeath = chanceDeath;
        this.damage = damage;
    }

    public String getName() {
        return name;
    }

    public int getMealsEaten() {
        return mealsEaten;
    }

    public int getChanceDeath() {
        return chanceDeath;
    }

    public int getDamage() {
        return damage;
    }

}
