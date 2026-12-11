/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.IntStream;

/**
 *
 * @author Piet
 */
public class day_05 {
    
    private static int day = 5;
    private static boolean test = false;
    
    private static List<Command> commands = new ArrayList<>();
    private int nrOfButtons;
    
    public static void main(String... args) throws IOException {
        getInput();
        solveA();
//        var str = "0";
//        var list = List.of(0, 1, 3);
//        for (var i: list) {
//            str = decodeString(str, commands.get(i));
//        }
//        System.out.println(str);
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        var temp = Arrays.asList(Files.readAllLines(path).get(0).split("\\s+"));
        for (var s: temp) {
            var soort = s.contains("/") ? Soort.Verkortend :
                        s.contains("*") ? Soort.Verlengend :
                        s.contains("->") ? Soort.Gelijk :
                        s.contains("b") ? Soort.Verkortend :
                        s.contains("o") ? Soort.Verlengend :
                                          Soort.Verlengend
            ;
            if (soort == null) {
                throw new RuntimeException("unknown command " + s);
            }
            var c = new Command(s, soort);
            commands.add(c);
        }
    }
    
    private static void solveA() {
        var set = new HashSet<String>();
        for (int i = 0; i < commands.size(); i++) {
            var str1 = decodeString("0", commands.get(i).command());
            set.add(str1);
            for (int j = 0; j < commands.size(); j++) {
                var str2 = decodeString(str1, commands.get(j).command());
                set.add(str2);
                for (int k = 0; k < commands.size(); k++) {
                    var str3 = decodeString(str2, commands.get(k).command());
                    set.add(str3);
                }
            }
        }
        var result = set.stream()
            .mapToLong(s -> Long.parseLong(s))
            .sum()
        ;
        System.out.println("A: " + result);
    }
    
    private static void solveB() {
        var array = new boolean[10000];
        var queue = new LinkedList<String>();
        array[0] = true;
        queue.add("0");
        while(!queue.isEmpty()) {
            var string = queue.removeFirst();
            if (string.equals("19")) {
                int a = 0;
            }
            for (var s: commands) {
                var t = decodeString(string, s.command());
                if (t.length() > 4) {
                    t = string;
                }       
                var x = Integer.parseInt(t);
                if (!array[x]) {
                    // nieuw getal
                    array[x] = true;
                    queue.add(t);
                }
            }
        }
        var result = IntStream.range(0, 10000)
            .filter(i -> array[i])
            .mapToLong(i -> i)
            .sum()
        ;
        System.out.println("B: " + result);
        
    }
    
    private static String decodeString(String origin, String command) {
        if (command.startsWith("[*")) {
            var x = command.charAt(2)- '0';
            var t = Integer.parseInt(origin); 
            return "" + (t * x);
        }
        if (command.startsWith("[/")) {
            var x = command.charAt(2) - '0';
            var t = Integer.parseInt(origin);
            return "" + (t / x);
        }
        if (command.charAt(2) == '-') {
            var x = command.substring(1, 2);
            var y = command.substring(4, 5);
            var result = origin.replaceAll(x, y);
            return result;
        }
        if (command.startsWith("[o")) {
            var result = "" + Integer.toOctalString(Integer.parseInt(origin));
            return result;
        }
        if (command.startsWith("[b")) {
            var result = origin.substring(0, origin.length() - 1);
            if (result.isEmpty()) result = "0";
            return result;
        }
        var v = command.charAt(1);
        if (Character.isDigit(command.charAt(1))) {
            return origin.equals("0") ? "" + v : origin + v;
        }
        else {
            throw new RuntimeException("unrecognized input " + command);
        }
    }
}

enum Soort {
    Verlengend, Verkortend, Gelijk;
}

record Command(String command, Soort soort){}
