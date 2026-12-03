/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import static java.util.stream.Collectors.joining;
import java.util.stream.Stream;

/**
 *
 * @author Piet
 */
public class day_02 {
    
    private static int day = 2;
    private static boolean test = true;
    
    private static String base = "roygbv";
    private static Map<Character, Map<Character, Integer>> distances = new HashMap<>();
    private static Comparator<Character> comp;
    
    private static String input;
    
    static {
        var len = base.length();
        for (int i = 0; i < len; i++) {
            for (int j = 0; j < len; j++) {
                var d = j - i < 1 ? j - i + len : j - i;
                var from = base.charAt(i);
                var to = base.charAt(j);
                distances.computeIfAbsent(from, k -> new HashMap<>()).put(to, d);
            }
        }
        var map = Map.of('r', 0, 'v', 1, 'b', 2, 'g', 3, 'y', 4, 'o', 5);
        comp = Comparator.comparingInt(c -> map.get(c));
    }
    
    public static void main(String... args) throws IOException {
        getInput();
        solveA();
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        var temp = Files.readAllLines(path);
        input = temp.getFirst();
    }
    
    private static void solveGeneral(String s, String t) {
        var currentChar = base.charAt(0);
        var result = 0;
        for (var c: s.toCharArray()) {
            var d = distances.get(currentChar).get(c);
            result += d;
            currentChar = c;
        }
        System.out.println(t + ": " + result);
    }
    
    private static void solveA() {
        solveGeneral(input, "A");
    }
    
    private static void solveB() {
//        var t = "groovyyoyo";
        var copy = input.chars()
            .mapToObj(i -> (char) i)
            .sorted(comp)
            .map(c -> "" + c)
            .collect(joining())
        ;
        solveGeneral(copy, "B");
    }
}
