/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aoc2026;

import java.awt.Point;
import java.io.IOException;
import java.nio.file.Files;
import java.util.stream.IntStream;

/**
 *
 * @author Piet
 */
public class day_03 {
    
    private static int day = 3;
    private static boolean test = false;
    
    private static int[][] input;
    
    public static void main(String... args) throws IOException {
        getInput();
        solveA();
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        input = Files.lines(path)
            .map(s -> s.chars().toArray())
            .toArray(int[][]::new)
        ;
    }
    
    private static void solveA() {
        var result = 0L;
        for (var r = 0; r < input.length; r++) {
            for (var c = 0; c < input[r].length; c++) {
                result += nrOfSquares(r, c);
            }
        }
        System.out.println("A: " + result);
    }
    
    private static void solveB() {
        var result = 0L;
        for (int r = 0; r < input.length; r++) {
            for (int c = 0; c < input[r].length; c++) {
                result += nrOfSquaresB(r, c);
            }
        }
        System.out.println("B: " + result);
    }
    
    private static long nrOfSquares(int row, int col) {
        if (input[row][col] != '#') return 0L;
        var result = 0L;
        for (int d = 1; col + d < input[0].length; d++) {
            var p = getSquare(row, col, 0, d);
            if (p == null) continue;
            if (isSquare(p)) result++;
        }
        return result;
    }
    
    private static long nrOfSquaresB(int row, int col) {
        var result = nrOfSquares(row, col);
        for (int dr = 1; row + dr < input.length; dr++) {
            for (int dc = 1; col + dc < input[0].length; dc++) {
                var p = getSquare(row, col, dr, dc);
                if (p == null) continue;
                if (isSquare(p)) result++;
            } 
        }
        return result;
    }
    
    private static Point[] getSquare(int row, int col, int dr, int dc) {
        var p1 = new Point(row, col);
        var p2 = new Point(row + dr, col + dc);
        var p3 = new Point(row + dr + dc, col + dc - dr);
        var p4 = new Point(row + dc, col - dr);
        if (!(pointInInput(p1))) return null;
        if (!(pointInInput(p2))) return null;
        if (!(pointInInput(p3))) return null;
        if (!(pointInInput(p4))) return null;
        return new Point[]{p1, p2, p3, p4};
    }
    
    private static boolean pointInInput(Point p) {
        if (p == null) return false;
        return p.x >= 0 && p.y >= 0 && p.x < input.length && p.y < input[0].length;
    }
    
    private static boolean isTree(Point p) {
        return input[p.x][p.y] == '#';
    }
    
    private static boolean isSquare(Point[] p) {
        return isTree(p[0]) && isTree(p[1]) && isTree(p[2]) && isTree(p[3]);
    }
    
    
    
    //**************************************************************************
    
    
}
