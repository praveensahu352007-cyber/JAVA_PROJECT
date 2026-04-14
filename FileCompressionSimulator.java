// ============================================================
//  File Compression Simulator - Using Core Java & OOP Concepts
//  Student Reg No: RU-100-01-00012
//  Course: Object Oriented Programming with Java
//  Session: 2025-26
//  Guide: Mr. Santanu Sasmal, IBM SME & Expert
// ============================================================

import java.util.*;

// ─────────────────────────────────────────────────────────────
// BASE CLASS: Compressor
// Defines common attributes and default compression behaviour
// ─────────────────────────────────────────────────────────────
abstract class Compressor {

    protected String algorithmName;
    protected String inputData;

    // Constructor
    public Compressor(String algorithmName, String inputData) {
        this.algorithmName = algorithmName;
        this.inputData     = inputData;
    }

    // Abstract method - must be overridden by subclasses
    public abstract String compress();

    // Calculate compression ratio
    public double getCompressionRatio(String compressed) {
        if (inputData.length() == 0) return 0;
        return ((double)(inputData.length() - compressed.length()) / inputData.length()) * 100;
    }

    // Display results - common for all compressors
    public void displayResult() {
        String compressed = compress();
        System.out.println("--------------------------------------------");
        System.out.println("Algorithm     : " + algorithmName);
        System.out.println("Original Data : " + inputData);
        System.out.println("Original Size : " + inputData.length() + " characters");
        System.out.println("Compressed    : " + compressed);
        System.out.println("Compressed Sz : " + compressed.length() + " characters");
        System.out.printf ("Compression   : %.2f%%%n", getCompressionRatio(compressed));
        System.out.println("--------------------------------------------");
    }

    // Getters
    public String getAlgorithmName() { return algorithmName; }
    public String getInputData()     { return inputData; }
}


// ─────────────────────────────────────────────────────────────
// SUBCLASS 1: RLECompressor (Run-Length Encoding)
// Best for data with repeated consecutive characters
// e.g. "AAABBBCC" → "3A3B2C"
// ─────────────────────────────────────────────────────────────
class RLECompressor extends Compressor {

    public RLECompressor(String inputData) {
        super("Run-Length Encoding (RLE)", inputData);
    }

    @Override
    public String compress() {
        if (inputData == null || inputData.isEmpty()) return "";

        StringBuilder result = new StringBuilder();
        int i = 0;

        while (i < inputData.length()) {
            char current = inputData.charAt(i);
            int count = 1;

            // Count consecutive identical characters
            while (i + count < inputData.length()
                    && inputData.charAt(i + count) == current) {
                count++;
            }

            // If count is 1, just add the character (no number needed)
            if (count > 1) {
                result.append(count).append(current);
            } else {
                result.append(current);
            }
            i += count;
        }
        return result.toString();
    }
}


// ─────────────────────────────────────────────────────────────
// SUBCLASS 2: HuffmanCompressor (Huffman Coding Simulation)
// Assigns shorter codes to more frequent characters
// Simulates frequency analysis and encoding output
// ─────────────────────────────────────────────────────────────
class HuffmanCompressor extends Compressor {

    public HuffmanCompressor(String inputData) {
        super("Huffman Coding (Simulated)", inputData);
    }

    @Override
    public String compress() {
        if (inputData == null || inputData.isEmpty()) return "";

        // Step 1: Build frequency map
        Map<Character, Integer> freqMap = new LinkedHashMap<>();
        for (char c : inputData.toCharArray()) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }

        // Step 2: Sort characters by frequency (descending)
        List<Map.Entry<Character, Integer>> entries = new ArrayList<>(freqMap.entrySet());
        entries.sort((a, b) -> b.getValue() - a.getValue());

        // Step 3: Assign codes — most frequent gets shortest code
        Map<Character, String> codeMap = new LinkedHashMap<>();
        String[] codes = {"0", "1", "00", "01", "10", "11",
                          "000", "001", "010", "011", "100",
                          "101", "110", "111"};
        int codeIndex = 0;
        for (Map.Entry<Character, Integer> entry : entries) {
            if (codeIndex < codes.length) {
                codeMap.put(entry.getKey(), codes[codeIndex++]);
            } else {
                codeMap.put(entry.getKey(), "1111" + codeIndex);
            }
        }

        // Step 4: Encode the input
        StringBuilder encoded = new StringBuilder();
        for (char c : inputData.toCharArray()) {
            encoded.append(codeMap.get(c)).append(" ");
        }

        // Step 5: Print the code table for reference
        System.out.println("\n  [Huffman Code Table]");
        for (Map.Entry<Character, String> e : codeMap.entrySet()) {
            System.out.printf("  '%c' (freq:%d) => %s%n",
                e.getKey(), freqMap.get(e.getKey()), e.getValue());
        }

        return encoded.toString().trim();
    }
}


// ─────────────────────────────────────────────────────────────
// SUBCLASS 3: KeywordCompressor (Dictionary / Keyword Encoding)
// Replaces common words with short tokens to save space
// e.g. "the" → "#1", "and" → "#2"
// ─────────────────────────────────────────────────────────────
class KeywordCompressor extends Compressor {

    // Dictionary of common words mapped to short codes
    private static final Map<String, String> DICTIONARY = new LinkedHashMap<>();

    static {
        DICTIONARY.put("the",    "#1");
        DICTIONARY.put("and",    "#2");
        DICTIONARY.put("is",     "#3");
        DICTIONARY.put("are",    "#4");
        DICTIONARY.put("for",    "#5");
        DICTIONARY.put("in",     "#6");
        DICTIONARY.put("of",     "#7");
        DICTIONARY.put("to",     "#8");
        DICTIONARY.put("a",      "#9");
        DICTIONARY.put("this",   "#A");
        DICTIONARY.put("that",   "#B");
        DICTIONARY.put("it",     "#C");
        DICTIONARY.put("with",   "#D");
        DICTIONARY.put("as",     "#E");
        DICTIONARY.put("java",   "#F");
        DICTIONARY.put("data",   "#G");
        DICTIONARY.put("class",  "#H");
        DICTIONARY.put("object", "#I");
    }

    public KeywordCompressor(String inputData) {
        super("Keyword / Dictionary Encoding", inputData);
    }

    @Override
    public String compress() {
        if (inputData == null || inputData.isEmpty()) return "";

        String result = inputData.toLowerCase();

        // Replace each dictionary word with its token
        for (Map.Entry<String, String> entry : DICTIONARY.entrySet()) {
            // Use word-boundary simulation with spaces
            result = result.replace(" " + entry.getKey() + " ", " " + entry.getValue() + " ");
            // Handle start of string
            if (result.startsWith(entry.getKey() + " ")) {
                result = entry.getValue() + result.substring(entry.getKey().length());
            }
        }

        return result;
    }
}


// ─────────────────────────────────────────────────────────────
// MAIN CLASS: FileCompressionSimulator
// Demonstrates polymorphism — all compressors used via
// the base Compressor reference
// ─────────────────────────────────────────────────────────────
public class FileCompressionSimulator {

    public static void main(String[] args) {

        System.out.println("============================================");
        System.out.println("   FILE COMPRESSION SIMULATOR");
        System.out.println("   Using Core Java & OOP Concepts");
        System.out.println("   Reg No: RU-100-01-00012");
        System.out.println("============================================\n");

        // ── TEST 1: RLE Compression ──────────────────────────
        System.out.println(">>> TEST 1: Run-Length Encoding (RLE)");
        Compressor c1 = new RLECompressor("AAABBBCCDDDDEEEE");
        c1.displayResult();

        System.out.println();

        Compressor c2 = new RLECompressor("AAAAAAAABBBBBCCD");
        c2.displayResult();

        // ── TEST 2: Huffman Coding ───────────────────────────
        System.out.println("\n>>> TEST 2: Huffman Coding (Simulated)");
        Compressor c3 = new HuffmanCompressor("HELLO");
        c3.displayResult();

        System.out.println();

        Compressor c4 = new HuffmanCompressor("ABRACADABRA");
        c4.displayResult();

        // ── TEST 3: Keyword / Dictionary Encoding ───────────
        System.out.println("\n>>> TEST 3: Keyword / Dictionary Encoding");
        Compressor c5 = new KeywordCompressor(
            "java is the best language and this is a class in java"
        );
        c5.displayResult();

        // ── POLYMORPHISM DEMO ─────────────────────────────────
        System.out.println("\n>>> POLYMORPHISM DEMO");
        System.out.println("Using base class reference for all compressor types:\n");

        // Array of base class references — runtime polymorphism
        Compressor[] compressors = {
            new RLECompressor("RRRRGGGGBBBB"),
            new HuffmanCompressor("MISSISSIPPI"),
            new KeywordCompressor("the data is in the object and the class")
        };

        for (Compressor comp : compressors) {
            // Java dynamically calls the correct compress() at runtime
            String result = comp.compress();
            System.out.printf("[%-35s] %d chars -> %d chars%n",
                comp.getAlgorithmName(),
                comp.getInputData().length(),
                result.length());
        }

        System.out.println("\n============================================");
        System.out.println("   Simulation Complete!");
        System.out.println("============================================");
    }
}
