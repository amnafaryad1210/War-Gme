public class EliteWarrior extends Warrior {
    private int armorLevel;
    private String specialSkill;


    public EliteWarrior(String name, int health, int level, String weaponType, int strength,
                        int armorLevel, String specialSkill) {
        super(name, health, level, weaponType, strength);
        this.armorLevel = armorLevel;
        this.specialSkill = specialSkill;
    }

    public int getArmorLevel()
    { return armorLevel; }
    public String getSpecialSkill()
    { return specialSkill; }


    public void setArmorLevel(int armorLevel)
    { this.armorLevel = armorLevel; }
    public void setSpecialSkill(String specialSkill)
    { this.specialSkill = specialSkill; }


    @Override
    public void defend() {
        System.out.println(getName() + " defends with armor level " + getArmorLevel() + "!");
    }

    @Override
    public int calculatePower() {
        return super.calculatePower() + getArmorLevel() * 3;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Armor Level: " + getArmorLevel() + ", Special Skill: " + getSpecialSkill());
    }


    public void useSpecialMove() {
        System.out.println(getName() + " uses special skill: " + getSpecialSkill() + "!");
    }
}