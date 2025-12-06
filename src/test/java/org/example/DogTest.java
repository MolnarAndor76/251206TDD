package org.example;

import junit.framework.TestCase;
import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class DogTest extends TestCase {
    private Dog dog;
    @BeforeEach
    void init(){
        dog = new Dog("Paca");
    }

    @Test
    public void test_InitialEnergyLevel(){
        int expected = 100;
        int actual = dog.getEnergyLevel();
    }

    @Test
    public void test_after2Barks(){
        dog.bark();
        dog.bark();
        int expected = 60;
        int actual = dog.getEnergyLevel();
    }

    @Test
    public void test_after3Barks(){
        dog.bark();
        dog.bark();
        dog.bark();
        int expected = 40;
        int actual = dog.getEnergyLevel();
    }
}