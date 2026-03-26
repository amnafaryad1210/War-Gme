public class GameCharacter {
    private String name;
    private int health;
    private int level;

    public GameCharacter(String name, int health, int level) {
        this.name = name;
        this.health = health;
        this.level = level;
    }

    public String getName()
    { return name; }
    public int getHealth()
    { return health; }
    public int getLevel()
    { return level; }


    public void setName(String name)
    { this.name = name; }
    public void setHealth(int health)
    { this.health = health; }
    public void setLevel(int level)
    { this.level = level; }
    
    public void displayInfo() {
        System.out.println("Name: " + getName() + ", Health: " + getHealth() + ", Level: " + getLevel());
    }

    public void attack() {
        System.out.println(getName() + " attacks!");
    }

    public void defend() {
        System.out.println(getName() + " defends!");
    }

    public int calculatePower() {
        return getHealth() * getLevel();
    }
}