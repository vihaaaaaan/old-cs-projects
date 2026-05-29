
public class Animal {

    private String name;
    private int mealsEaten;
    private int chanceDeath;

    public Animal(String name, int mealsEaten, int chanceDeath) {
        this.name = name;
        this.mealsEaten = mealsEaten;
        this.chanceDeath=chanceDeath;
    }

    public String getName() {
        return name;
    }

    public int getMealsEaten() {
        return mealsEaten;
    }

    public int getChanceDeath(){
        return chanceDeath;
    }

}
