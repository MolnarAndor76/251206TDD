package org.example;

public class Dog extends Animal{

    private int energyLevel = 100;

    public Dog(String name) {
        super(name);
    }

    @Override
    public void makeSound() {
        System.out.println("woof");
    }

    public void bark(){
        energyLevel -= 20;
    }

    public void eat(){
        energyLevel +=100;
    }

    public int getEnergyLevel() {
        return energyLevel;
    }
}
