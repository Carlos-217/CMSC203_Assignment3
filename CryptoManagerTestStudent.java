package project3;


import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class CryptoManagerTestStudent {

   
    @Test
    public void testIsStringInBoundsNormal() {
        assertTrue(CryptoManager.isStringInBounds("CHICKEN CHICK"));
    }

    @Test
    public void testIsStringInBoundsInvalid() {
        assertFalse(CryptoManager.isStringInBounds("howdy")); // lowercase not allowed
    }

    
    @Test
    public void testCaesarEncryptionDecryption() {
        String text = "STAFF";
        int key = 5;
        assertEquals(text, CryptoManager.caesarDecryption(
                CryptoManager.caesarEncryption(text, key), key));
    }

    @Test
    public void testCaesarZeroKey() {
        String text = "ZERO";
        int key = 0;
        assertEquals(text, CryptoManager.caesarEncryption(text, key));
    }

    
    @Test
    public void testVigenereEncryptionDecryption() {
        String text = "CODING ERROR";
        String key = "KEY";
        assertEquals(text, CryptoManager.vigenereDecryption(
                CryptoManager.vigenereEncryption(text, key), key));
    }

    @Test
    public void testVigenereSingleCharacter() {
        String text = "T";
        String key = "R";
        assertEquals(text, CryptoManager.vigenereDecryption(
                CryptoManager.vigenereEncryption(text, key), key));
    }

  
    @Test
    public void testPlayfairEncryptionDecryption() {
        String text = "TESTING CODE";
        String key = "SECRET";
        assertEquals(text, CryptoManager.playfairDecryption(
                CryptoManager.playfairEncryption(text, key), key));
    }

    @Test
    public void testPlayfairOddLength() {
        String text = "PRO";
        String key = "KEY";
        assertEquals(text, CryptoManager.playfairDecryption(
                CryptoManager.playfairEncryption(text, key), key));
    }

    @Test
    public void testPlayfairSymbols() {
        String text = "*+,";
        String key = "KEY";
        String encrypted = CryptoManager.playfairEncryption(text, key);
        String decrypted = CryptoManager.playfairDecryption(encrypted, key);
        assertEquals(text, decrypted);
    }
}