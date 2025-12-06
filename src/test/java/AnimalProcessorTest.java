import org.example.Animal;
import org.example.AnimalProcessor;
import org.example.Cat;
import org.example.Dog;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class AnimalProcessorTest {
    private AnimalProcessor animalProcessor = new AnimalProcessor();

    @Test
    public void test_getOwnerInspection_takeATreat(){
        Animal cat = new Cat("cicafej");
        String excepted = "Give him a treat!";
        String actual = animalProcessor.getInstructionToOwner(cat);
        assertEquals(excepted, actual);
    }
    @Test
    public void test_getOwnerInstruction_goForAWalk(){
        Animal dog = new Dog("virsli");
        String expected = "Go for a walk!";
        String actual = animalProcessor.getInstructionToOwner(dog);
        assertEquals(expected, actual);
    }
    @Test
    public void test_getOwnerInstruction_UnknownAnimal(){
        String expected = "Unknown animal";
        String actual = animalProcessor.getInstructionToOwner(null);
    }


}
