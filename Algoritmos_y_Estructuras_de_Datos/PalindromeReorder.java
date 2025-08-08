package Algoritmos_y_Estructuras_de_Datos;
import java.util.HashMap;
import java.util.Map;

public class PalindromeReorder {
    public static void main(String[] args) {
        String[] tests = {
            "asdasdasdasdf",        // ejemplo 1
            "aepriorpio",           // ejemplo 2
            "laTinaLavaAnita",      // ejemplo 3 (mezcla mayúsc/minúsc)
            "",                     // caso vacío
            "a",                    // caso un carácter
            "aa",                   // ya es palíndromo
            "abc",                  // imposible
            "aabbcc",               // pares iguales
            "aabbb",                // un carácter impar
            "AaBbCc",               // case-insensitive
            "zzxyzyz",              // prueba adicional
            "noon",                 // ya palíndromo
            "RaceCar",              // palíndromo mayúsc/minúsc
            "123321",               // números
            "122",                  // un dígito impar
            "!!!",                  // caracteres especiales
            "a!a",                  // mezcla letras y símbolos
            "abcabcabc",            // imposible, 3 caracteres con impares
            "kkkkkkkk",             // un solo carácter repetido
            "abababab",             // todos pares
            "aabbccc",              // un carácter impar y resto pares
            "WasItACarOrACatISaw",  // frase famosa sin espacios
            "madamimadam",          // ya palíndromo
            "palindrome",           // imposible
            "xyz",                  // imposible
            "xxyyzz",               // todos pares
            "xxyyzzz"               // un impar
        };

        for (String t : tests) {
            String result = buildPalindrome(t);
            // Visualizar claramente cuando la salida es la cadena vacía
            String printableResult = (result.isEmpty()) ? "[empty string]" : result;
            System.out.printf("input = \"%s\" -> output = \"%s\"%n", t, printableResult);
        }
    }

    public static String buildPalindrome(String s) {
        if (s == null) return "Not Possible";
        s = s.toLowerCase();
        Map<Character, Integer> freq = new HashMap<>();
        int oddCount = 0;
        char oddChar = '\0';
        StringBuilder leftHalf = new StringBuilder();
        StringBuilder rightHalf = new StringBuilder();
        
        for (char c : s.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            if (entry.getValue() % 2 != 0) {
                oddCount++;
                oddChar = entry.getKey();
            }
        }
        if (oddCount > 1) return "Not Possible";

        for (Map.Entry<Character, Integer> entry : freq.entrySet()) {
            int halfCount = entry.getValue() / 2;
            for (int i = 0; i < halfCount; i++) {
                leftHalf.append(entry.getKey());
            }
        }

        rightHalf = new StringBuilder(leftHalf).reverse();

        if (oddCount == 1) {
            return leftHalf.toString() + oddChar + rightHalf.toString();
        } else {
            return leftHalf.toString() + rightHalf.toString();
        }
    }
}
