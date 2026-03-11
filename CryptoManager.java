package project3;

/*
 * Class: CMSC203 31776
 * Instructor: Professor Tanveer
 * Description: This program encrypts and decrypts text using methods such as 
				the Caesar, Vigenere, and Playfair ciphers, 
				ensuring that all characters are within the ASCII range.

 * Due: 03/10/26
 * Platform/compiler:
 * I pledge that I have completed the programming  assignment independently. 
*  I have not copied the code from a student or any source. 
*  I have not given my code to any student.
*  Print your Name here: Carlos Zamora
*/


/**
 * This is a utility class that encrypts and decrypts a phrase using three
 * different approaches. 
 * 
 * The first approach is called the Vigenere Cipher.Vigenere encryption 
 * is a method of encrypting alphabetic text based on the letters of a keyword.
 * 
 * The second approach is Playfair Cipher. It encrypts two letters (a digraph) 
 * at a time instead of just one.
 * 
 * The third approach is Caesar Cipher. It is a simple replacement cypher. 
 * 
 * @author Huseyin Aygun
 * @version 8/3/2025
 */

public class CryptoManager { 

    private static final char LOWER_RANGE = ' ';
    private static final char UPPER_RANGE = '_';
    private static final int RANGE = UPPER_RANGE - LOWER_RANGE + 1;
    // Use 64-character matrix (8X8) for Playfair cipher  
    private static final String ALPHABET64 = "ABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!\"#$%&'()*+,-./:;<=>?@[\\]^_";
    private static final int MATRIX_SIZE = 8; // 8x8 Playfair matrix
    
    
    public static boolean isStringInBounds(String plainText) {
        for (int i = 0; i < plainText.length(); i++) {
            if (!(plainText.charAt(i) >= LOWER_RANGE && plainText.charAt(i) <= UPPER_RANGE)) {
                return false;
            }
        }
        return true;
    }

	/**
	 * Vigenere Cipher is a method of encrypting alphabetic text 
	 * based on the letters of a keyword. It works as below:
	 * 		Choose a keyword (e.g., KEY).
	 * 		Repeat the keyword to match the length of the plaintext.
	 * 		Each letter in the plaintext is shifted by the position of the 
	 * 		corresponding letter in the keyword (A = 0, B = 1, ..., Z = 25).
	 */   


    	public static String vigenereEncryption(String plainText, String key) {

    	    String encryptedText = "";
    	    int keyPos = 0;
    	    int keyLength = key.length();

    	    for (int i = 0; i < plainText.length(); i++) {

    	        int plainIndex = plainText.charAt(i) - LOWER_RANGE;
    	        int keyIndex = key.charAt(keyPos) - LOWER_RANGE;

    	        int newIndex = (plainIndex + keyIndex) % RANGE;

    	        encryptedText = encryptedText + (char)(newIndex + LOWER_RANGE);

    	        keyPos++;
    	        if (keyPos == keyLength) {
    	            keyPos = 0;
    	        }
    	    }

    	    return encryptedText;
    	}
  
        

    // Vigenere Decryption
    	public static String vigenereDecryption(String encryptedText, String key) {

    	    String decryptedText = "";
    	    int keyPos = 0;
    	    int keyLength = key.length();

    	    for (int i = 0; i < encryptedText.length(); i++) {

    	        int encryptedIndex = encryptedText.charAt(i) - LOWER_RANGE;
    	        int keyIndex = key.charAt(keyPos) - LOWER_RANGE;

    	        int newIndex = (encryptedIndex - keyIndex) % RANGE;

    	        if (newIndex < 0) {
    	            newIndex += RANGE;
    	        }

    	        decryptedText = decryptedText + (char)(newIndex + LOWER_RANGE);

    	        keyPos++;
    	        if (keyPos == keyLength) {
    	            keyPos = 0;
    	        }
    	    }

    	    return decryptedText;
    	}


	/**
	 * Playfair Cipher encrypts two letters at a time instead of just one.
	 * It works as follows:
	 * A matrix (8X8 in our case) is built using a keyword
	 * Plaintext is split into letter pairs (e.g., ME ET YO UR).
	 * Encryption rules depend on the positions of the letters in the matrix:
	 *     Same row: replace each letter with the one to its right.
	 *     Same column: replace each with the one below.
	 *     Rectangle: replace each letter with the one in its own row but in the column of the other letter in the pair.
	 */    

    
    	public static String playfairEncryption(String plainText, String key) {

    	    char[][] matrix = buildPlayfairMatrix(key);
    	    String encryptedText = "";

    	    for (int i = 0; i < plainText.length(); i += 2) {

    	        char first = plainText.charAt(i);
    	        char second;

    	        if (i + 1 < plainText.length()) {
    	            second = plainText.charAt(i + 1);
    	        } else {
    	            second = 'X';   // padding if odd length
    	        }

    	        if (ALPHABET64.indexOf(first) == -1) {
    	            first = ' ';
    	        }

    	        if (ALPHABET64.indexOf(second) == -1) {
    	            second = ' ';
    	        }

    	        int[] posA = findPosition(matrix, first);
    	        int[] posB = findPosition(matrix, second);

    	        if (posA[0] == posB[0]) { // Same row

    	            int row = posA[0];
    	            int colA = posA[1] + 1;
    	            int colB = posB[1] + 1;

    	            if (colA >= MATRIX_SIZE) colA = 0;
    	            if (colB >= MATRIX_SIZE) colB = 0;

    	            encryptedText += matrix[row][colA];
    	            encryptedText += matrix[row][colB];

    	        }

    	        else if (posA[1] == posB[1]) { // Same column

    	            int col = posA[1];
    	            int rowA = posA[0] + 1;
    	            int rowB = posB[0] + 1;

    	            if (rowA >= MATRIX_SIZE) rowA = 0;
    	            if (rowB >= MATRIX_SIZE) rowB = 0;

    	            encryptedText += matrix[rowA][col];
    	            encryptedText += matrix[rowB][col];

    	        }

    	        else { // Rectangle swap

    	            encryptedText += matrix[posA[0]][posB[1]];
    	            encryptedText += matrix[posB[0]][posA[1]];
    	        }
    	    }

    	    return encryptedText;
    	}

    // Vigenere Decryption
   
    	public static String playfairDecryption(String encryptedText, String key) {

    	    char[][] matrix = buildPlayfairMatrix(key);
    	    String decryptedText = "";

    	    for (int i = 0; i < encryptedText.length(); i += 2) {

    	        char first = encryptedText.charAt(i);
    	        char second = encryptedText.charAt(i + 1);

    	        if (ALPHABET64.indexOf(first) == -1) {
    	            first = ' ';
    	        }

    	        if (ALPHABET64.indexOf(second) == -1) {
    	            second = ' ';
    	        }

    	        int[] posA = findPosition(matrix, first);
    	        int[] posB = findPosition(matrix, second);

    	        if (posA[0] == posB[0]) { // Same row

    	            int row = posA[0];
    	            int colA = posA[1] - 1;
    	            int colB = posB[1] - 1;

    	            if (colA < 0) colA = MATRIX_SIZE - 1;
    	            if (colB < 0) colB = MATRIX_SIZE - 1;

    	            decryptedText += matrix[row][colA];
    	            decryptedText += matrix[row][colB];

    	        }

    	        else if (posA[1] == posB[1]) { // Same column

    	            int col = posA[1];
    	            int rowA = posA[0] - 1;
    	            int rowB = posB[0] - 1;

    	            if (rowA < 0) rowA = MATRIX_SIZE - 1;
    	            if (rowB < 0) rowB = MATRIX_SIZE - 1;

    	            decryptedText += matrix[rowA][col];
    	            decryptedText += matrix[rowB][col];

    	        }

    	        else { // Rectangle swap

    	            decryptedText += matrix[posA[0]][posB[1]];
    	            decryptedText += matrix[posB[0]][posA[1]];
    	        }
    	    }

    	    // remove padding X if it was added
    	    if (decryptedText.endsWith("X")) {
    	        decryptedText = decryptedText.substring(0, decryptedText.length() - 1);
    	    }

    	    return decryptedText;
    	}

    /**
     * Caesar Cipher is a simple substitution cipher that replaces each letter in a message 
     * with a letter some fixed number of positions down the alphabet. 
     * For example, with a shift of 3, 'A' would become 'D', 'B' would become 'E', and so on.
     */    
 
    public static String caesarEncryption(String plainText, int key) {

        String encryptedText = "";

        for (int i = 0; i < plainText.length(); i++) {

            int index = plainText.charAt(i) - LOWER_RANGE;
            int newIndex = (index + key) % RANGE;

            encryptedText = encryptedText + (char)(newIndex + LOWER_RANGE);
        }

        return encryptedText;
    }

    // Caesar Decryption
    public static String caesarDecryption(String encryptedText, int key) {

        String decryptedText = "";

        for (int i = 0; i < encryptedText.length(); i++) {

            int index = encryptedText.charAt(i) - LOWER_RANGE;
            int newIndex = (index - key) % RANGE;

            if (newIndex < 0) {
                newIndex += RANGE;
            }

            decryptedText = decryptedText + (char)(newIndex + LOWER_RANGE);
        }

        return decryptedText;
    }




// *************************  Below are helper methods ******************

//Build Playfair 8x8 matrix
private static char[][] buildPlayfairMatrix(String key) {
    char[][] matrix = new char[MATRIX_SIZE][MATRIX_SIZE];
    String usedChars = "";
    int row = 0, col = 0;

    // Insert key characters
    for (int i = 0; i < key.length(); i++) {
        char c = key.charAt(i);
        
        if (usedChars.indexOf(c) == -1) {
            matrix[row][col] = c;
            usedChars = usedChars + c;
            col++;
            
            if (col == MATRIX_SIZE) {
                col = 0;
                row++;
            }
        }
    }

    // Insert remaining alphabet characters
    for (int i = 0; i < ALPHABET64.length(); i++) {
    	
        char c = ALPHABET64.charAt(i);
        
        if (usedChars.indexOf(c) == -1) {
            matrix[row][col] = c;
            usedChars = usedChars + c;
            col++;
            
            if (col == MATRIX_SIZE) {
                col = 0;
                row++;
            }
        }
    }

    return matrix;
}

// Find position of character in matrix
private static int[] findPosition(char[][] matrix, char ch) {
	
    for (int row = 0; row < MATRIX_SIZE; row++) {
    	
        for (int col = 0; col < MATRIX_SIZE; col++) {
        	
            if (matrix[row][col] == ch) {
                return new int[]{row, col};
            }
        }
    }
    	return new int[] {-1, -1};
	}
}
