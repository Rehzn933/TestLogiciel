package com.example.demo.data;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
public class VoitureTest {

    // test du constructeur avec paramètres
    @Test
    void creerVoiture(){
        Voiture v = new Voiture("Toyota", 15000);
        assertEquals("Toyota", v.getMarque());
        assertEquals(15000, v.getPrix());
    }

    @Test
    void testSetMarque(){
        Voiture v = new Voiture();
        v.setMarque("Renault");
        assertEquals("Renault", v.getMarque());
    }

    @Test
    void testSetPrix(){
        Voiture v = new Voiture();
        v.setPrix(20000);
        assertEquals(20000, v.getPrix());
    }

    @Test
    void testSetId(){
        Voiture v = new Voiture();
        v.setId(5);
        assertEquals(5, v.getId());
    }

    @Test
    void testToString(){
        Voiture v = new Voiture("Peugeot", 12000);
        v.setId(1);
        String expected = "Car{marque='Peugeot', prix=12000, id=1}";
        assertEquals(expected, v.toString());
    }

}
