package com.example.demo.service;

import com.example.demo.data.Voiture;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


@SpringBootTest
public class StatistiqueTests {

    @MockBean
    StatistiqueImpl statistiqueImpl;

    // test que prixMoyen retourne bien l'echantillon simulé
    @Test
    void testPrixMoyen() throws ArithmeticException {
        Echantillon echantillon = new Echantillon(2, 15000);
        when(statistiqueImpl.prixMoyen()).thenReturn(echantillon);

        Echantillon result = statistiqueImpl.prixMoyen();

        assertEquals(2, result.getNombreDeVoitures());
        assertEquals(15000, result.getPrixMoyen());
        verify(statistiqueImpl).prixMoyen();
    }

    @Test
    void testAjouterVoiture() {
        Voiture voiture = new Voiture("BMW", 30000);
        statistiqueImpl.ajouter(voiture);
        // on vérifie que la méthode a bien été appelée
        verify(statistiqueImpl).ajouter(voiture);
    }

    @Test
    void testPrixMoyenAvecUneVoiture() throws ArithmeticException {
        Echantillon echantillon = new Echantillon(1, 20000);
        when(statistiqueImpl.prixMoyen()).thenReturn(echantillon);

        Echantillon result = statistiqueImpl.prixMoyen();

        assertEquals(1, result.getNombreDeVoitures());
        assertEquals(20000, result.getPrixMoyen());
    }

}
