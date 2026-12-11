/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.awt.Point;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 *
 * @author Piet
 */
public class day_06 {
    
    private static int day = 6;
    private static boolean test = false;
    
    private static Map<Long, Set<Long>> input = new HashMap<>();
    private static Map<Point, Long> map = new HashMap<>();
    
    public static void main(String... args) throws IOException {
        getInput();
        solveA();
        System.out.println("*************************");
        System.out.println("");
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        var list = Files.readAllLines(path);
        for (var s: list) {
            var arr = s.split("-");
            var key = Long.parseLong(arr[0]);
            var val = Arrays.stream(arr[1].split(","))
                .map(Long::parseLong)
                .toList()
            ;
            for (var t: val) {
                input.computeIfAbsent(key, k -> new HashSet<>()).add(t);
            }
            for (var t: val) {
                input.computeIfAbsent(t, k -> new HashSet<>()).add(key);
            }
        }
    }
    
    private static void solveA() {
        var size = (int) (Math.sqrt(input.size()) + .1);
        if (size % 2 != 1) {
            throw new RuntimeException("size is even!");
        }
        var unmappedPoints = new HashSet<>(input.keySet());
        // bepalen van het eerste hoekpunt
        var corner = input.entrySet().stream()
            .filter(e -> e.getValue().size() == 2)
            .map(e -> e.getKey())
            .findFirst()
            .get()
        ;
//        var corner = 4L;
        map.put(new Point(0, 0), corner);
        unmappedPoints.remove(corner);
        System.out.println(map);
        // diagonaalswijsinvullen van de andere punten
        for (int diagonal = 1; diagonal < 2 * size - 1; diagonal++) {
            // eerst de randpunten
            var p1 = new Point(0, diagonal);
            if (isValidPoint(p1, size)) {
                var pOrigin = new Point(0, diagonal - 1);
                var p1Val = input.get(map.get(pOrigin)).stream()
                    .filter(p -> input.get(p).size() < 4 && unmappedPoints.contains(p))
                    .findFirst()
                    .get()
                ;
                map.put(p1, p1Val);
                unmappedPoints.remove(p1Val);
            }
            
            var p2 = new Point(diagonal, 0);
            if (isValidPoint(p2, size)) {
                var pOrigin = new Point(diagonal - 1, 0);
                var p2Val = input.get(map.get(pOrigin)).stream()
                    .filter(p -> input.get(p).size() < 4 && unmappedPoints.contains(p))
                    .findFirst()
                    .get()
                ;
                map.put(p2, p2Val);
                unmappedPoints.remove(p2Val);
            }
            // dan de diagonaal aflopen
            for (int i = 1; i < diagonal; i++) {
                var p = new Point(i, diagonal - i);
                if (!isValidPoint(p, size)) continue;
                var pLeft = new Point(p.x - 1, p.y);
                var pUp = new Point(p.x, p.y - 1);
                var list1 = input.get(map.get(pLeft));
                var list2 = input.get(map.get(pUp));
                System.out.format("p: %s, pLeft:%s, pUp: %s%n", p, pLeft, pUp);
                System.out.println(list1);
                System.out.println(list2);
                var intersect = list1.stream()
                    .filter(list2::contains)
                    .filter(unmappedPoints::contains)
                    .findFirst()
                    .get()
                ;
                map.put(p, intersect);
                unmappedPoints.remove(intersect);
            }
        }
        var result = map.get(new Point(size / 2, size / 2));
        System.out.println("A: " + result);
    }
    
    private static boolean isValidPoint(Point p, int size) {
        return p.x >= 0 && p.x < size && p.y >= 0 && p.y < size;
    }
    
    private static void solveB() {
        var points= new Point[4];
        for (var e: map.entrySet()) {
            if (e.getValue() == 1L) {
                points[0] = e.getKey();
            }
            else if (e.getValue() == 2) {
                points[1] = e.getKey();
            }
            else if (e.getValue() == 3) {
                points[2] = e.getKey();
            }
            else if (e.getValue() == 2026) {
                points[3] = e.getKey();
            }
        }
        System.out.format("id 1: %s%n", points[0]);
        System.out.format("id 2: %s%n", points[1]);
        System.out.format("id 3: %s%n", points[2]);
        System.out.format("id 4: %s%n", points[3]);            
            
    }
}

