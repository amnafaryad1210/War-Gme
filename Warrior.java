public class Warrior extends GameCharacter {
    private String weaponType;
    private int strength;


    public Warrior(String name, int health, int level, String weaponType, int strength) {
        super(name, health, level);
        this.weaponType = weaponType;
        this.strength = strength;
    }

    public String getWeaponType()
    { return weaponType; }
    public int getStrength()
    { return strength; }

    public void setWeaponType(String weaponType)
    { this.weaponType = weaponType; }
    public void setStrength(int strength)
    { this.strength = strength; }


    @Override
    public void attack() {
        System.out.println(getName() + " attacks with " + getWeaponType() + "!");
    }

    @Override
    public int calculatePower() {
        return super.calculatePower() + getStrength() * 2;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Weapon: " + getWeaponType() + ", Strength: " + getStrength());
    }
}