package org.example;

import static org.junit.Assert.assertEquals;

import org.junit.Test;
import service.Calculatrice;

/**
 * Test unitaire pour le service Calculatrice.
 */
public class AppTest 
{
    @Test
    public void testSomme()
    {
        // Arrange
        Calculatrice calc = new Calculatrice();

        // Act
        double resultat = calc.somme(5.0, 3.0);

        // Assert
        assertEquals(8.0, resultat, 0.0001); // tolérance pour les doubles
    }
}
