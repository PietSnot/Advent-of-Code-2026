/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.util.Comparator;
import java.util.List;
import java.util.Map.Entry;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;

/**
 *
 * @author Piet
 */
public class day_01 {
    
    private static int day = 1;
    private static boolean test = false;
    
    private static List<Long> inputList;
    private static Comparator<Entry<Long, Long>> comp = Entry.comparingByValue();
    private static Comparator<Entry<Long, Long>> compInv = comp.reversed();
    
    public static void main(String... args) throws IOException {
        getInput();
        var start = System.currentTimeMillis();
        solveA();
        solveB();
        var end = System.currentTimeMillis();
        System.out.println("duurde: " + (end - start) / 1000 + " seconden");
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        try (var str = Files.lines(path)) {
            inputList = str.map(Long::valueOf).toList();
        }
    }
    
    private static void solveA() {
        var result = inputList.stream()
            .collect(groupingBy(s -> s, counting()))
            .entrySet().stream()
            .sorted(compInv)
            .map(s -> s.getKey())
            .limit(3)
            .reduce(1L, (a, b) -> a * b)
        ;
        System.out.println("A: " + result);
    }
    
    private static void solveB() {
        var result = inputList.stream()
            .collect(groupingBy(s -> s, counting()))
            .entrySet().stream()
            .sorted(comp)
            .map(s -> s.getKey())
            .limit(3)
            .reduce(1L, (a, b) -> a * b)
        ;
        System.out.println("B: " + result);
    }
}
