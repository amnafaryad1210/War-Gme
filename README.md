Name: Amna Faryad
Reg no: FA25-BSE-191
Assigned hierarchy:GameCharacter → Warrior → EliteWarrior
Brief Description of the Program

This Java program demonstrates multilevel inheritance and object-oriented programming concepts through a hierarchy of game characters:

Class Hierarchy:
GameCharacter → Base class with basic attributes: name, health, and level.
Warrior → Derived from GameCharacter, adds weaponType and strength.
EliteWarrior → Derived from Warrior, adds armorLevel and specialSkill.
Key Features:
All attributes are private and accessed/updated using setters and getters (encapsulation).
Each class has its own constructor, using this to assign attributes and super(...) to call parent constructors.
Methods like attack(), defend(), and calculatePower() are overridden in derived classes to show specialized behavior.
The displayInfo() method in each derived class calls super.displayInfo() first, then adds class-specific information.
Unique behavior in EliteWarrior includes a useSpecialMove() method.
Program Flow:
An EliteWarrior object is created with initial attributes (Original Stats).
Its methods (displayInfo(), attack(), defend(), useSpecialMove(), calculatePower()) are executed to show base and inherited behaviors.
Attributes are then updated using setters (After Upgradation), and the methods are called again to demonstrate how the object’s behavior changes with updated attributes.
Purpose:
Demonstrates inheritance, method overriding, encapsulation, constructor chaining, and polymorphism.
Shows how object state can be modified safely using setters while all methods reflect the updated state.
