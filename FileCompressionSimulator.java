// ==========================================
// File Compression Simulator (Easy Version)
// ==========================================
//Concept Used:
//Abstraction
//Inheritance
//Polymorphism
//Method Overriding
//Constructors
//Encapsulation
//Classes and Objects
//Arrays
//Loops
//Conditional Statements
//String Handling
//Abstract Class
//Abstract Method
//Runtime Polymorphism
//Constructor Chaining (super)
//Method Calling
//Array of Objects
//Run Length Encoding (RLE)
//Huffman Compression (Simulated)
//Dictionary/Keyword Compression
//String Class
//replace() Method
//charAt() Method
//length() Method
//Package Import (java.util.*)
//==========================================


import java.util.*;

// Abstract Parent Class
abstract class Compressor {

    String name;
    String data;

    // Constructor
    Compressor(String name, String data) {
        this.name = name;
        this.data = data;
    }

    // Abstract Method
    abstract String compress();

    // Common Display Method
    void showResult() {
        String result = compress();

        System.out.println("-----------------------------");
        System.out.println("Algorithm : " + name);
        System.out.println("Original  : " + data);
        System.out.println("Compressed: " + result);
        System.out.println("-----------------------------");
    }
}

// ==========================================
// RLE Compression Class
// ==========================================
class RLECompressor extends Compressor {

    RLECompressor(String data) {
        super("RLE Compression", data);
    }

    @Override
    String compress() {

        String result = "";
        int count;

        for (int i = 0; i < data.length(); i++) {

            count = 1;

            while (i < data.length() - 1 &&
                   data.charAt(i) == data.charAt(i + 1)) {
                count++;
                i++;
            }

            result = result + count + data.charAt(i);
        }

        return result;
    }
}

// ==========================================
// Simple Huffman Compression
// ==========================================
class HuffmanCompressor extends Compressor {

    HuffmanCompressor(String data) {
        super("Huffman Compression", data);
    }

    @Override
    String compress() {

        // Just reversing string for simulation
        String result = "";

        for (int i = data.length() - 1; i >= 0; i--) {
            result += data.charAt(i);
        }

        return result;
    }
}

// ==========================================
// Keyword Compression
// ==========================================
class KeywordCompressor extends Compressor {

    KeywordCompressor(String data) {
        super("Keyword Compression", data);
    }

    @Override
    String compress() {

        String result = data;

        result = result.replace("java", "#J");
        result = result.replace("class", "#C");
        result = result.replace("object", "#O");

        return result;
    }
}

// ==========================================
// Main Class
// ==========================================
public class FileCompressionSimulator {

    public static void main(String[] args) {

        System.out.println("FILE COMPRESSION SIMULATOR\n");

        // RLE
        Compressor c1 = new RLECompressor("AAABBBCC");
        c1.showResult();

        // Huffman
        Compressor c2 = new HuffmanCompressor("HELLO");
        c2.showResult();

        // Keyword
        Compressor c3 = new KeywordCompressor(
                "java class and object"
        );
        c3.showResult();

        // Polymorphism
        System.out.println("\nPOLYMORPHISM DEMO");

        Compressor arr[] = {
                new RLECompressor("AAAA"),
                new HuffmanCompressor("WORLD"),
                new KeywordCompressor("java object")
        };

        for (Compressor c : arr) {
            System.out.println(c.name + " -> " + c.compress());
        }
    }
}


