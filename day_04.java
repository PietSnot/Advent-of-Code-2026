/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import static java.util.stream.Collectors.counting;
import static java.util.stream.Collectors.groupingBy;
import static java.util.stream.Collectors.joining;
import java.util.stream.IntStream;

/**
 *
 * @author Piet
 */
public class day_04 {
    
    private static int day = 4;
    private static boolean test = false;
    
//    private static List<String> colors = List.of("r", "o", "y", "g", "b", "v");
    private static List<String> input;
    
//    private static Map<Integer, List<String>> all = new HashMap<>();
    
    public static void main(String... args) throws IOException {
        getInput();
//        var s = "gr";
//        var len = getMinimumLength(s);
//        System.out.println(len);
        solveA();
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        input = Files.lines(path).toList();
    }
    
    private static void solveA() {
        var result = 0L;
        var list = new ArrayList<String>();
        for (var s: input) {
            var len = getMinimumLength(s);
            result += len;
        }
        System.out.println("A: " + result);
    }
    
    private static void solveB() {
        var lang = input.stream().collect(joining());
        var len = lang.length();
        var result = getMinimumLength(lang);
        System.out.println("B: " + result);
    }
    
    private static int getMinimumLength(String s) {
        var result = 0;
        var arr = s.toCharArray();
        for (int len = 1; len <= arr.length; len++) {
            if (isProducer(arr, len)) {
                result = len;
                break;
            }
        }
        return result;
    }
    
    private static boolean isProducer(char[] arr, int L) {
        for (int i = 0; i < L; i++) {
            if (!indexIsOke(arr, i, L)) {
                return false;
            }
        }
        return true;
    }
    
    private static boolean indexIsOke(char[] arr, int index, int L) {
        var map = IntStream.iterate(index, i -> i < arr.length, i -> i + L)
            .mapToObj(i -> arr[i])
            .collect(groupingBy(Function.identity(), counting()))
        ;
        if (map.size() == 1) return true;
        if (map.size() > 2) return false;
        // map.size = 2
        var result = map.keySet().contains('?');
        return result;
    }
}
