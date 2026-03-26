public class Main {
    public static void main(String[] args) {
        // Create EliteWarrior object using constructor
        EliteWarrior ew = new EliteWarrior("Arthas", 100, 5, "Sword", 20, 10, "Bladestorm");

        System.out.println("=== Original Stats ===");
        ew.displayInfo();
        ew.attack();
        ew.defend();
        ew.useSpecialMove();
        System.out.println("Power: " + ew.calculatePower());

        ew.setHealth(120);
        ew.setArmorLevel(15);
        ew.setSpecialSkill("Frost Strike");
        ew.setStrength(25);
        ew.setWeaponType("Axe");

        System.out.println("\n=== After Upgradation ===");
        ew.displayInfo();
        ew.attack();
        ew.defend();
        ew.useSpecialMove();
        System.out.println("Power: " + ew.calculatePower());
    }
}