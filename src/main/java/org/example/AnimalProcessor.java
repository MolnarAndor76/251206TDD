package org.example;

public class AnimalProcessor {
    public String getInstructionToOwner(Animal animal){
        String animalType = "";

        if (animal instanceof Dog){
            animalType = "Dog";
        } else if(animal instanceof Cat){
            animalType = "Cat";
        }else{
            animalType = "unknown";
        }

        switch (animalType){
            case "Dog":
                return "Go for a walk!";
            case "Cat":
                return "Give him a treat!";
            case "unknown":
                return "Unknown animal";
            default:
                return "default";
        }

    }
}
