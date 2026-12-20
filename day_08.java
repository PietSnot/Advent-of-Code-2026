package aoc2026;

import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

/**
 *
 * @author Piet
 */
public class day_08 {
    
    private static int day = 8;
    private static boolean test = false;
    
    private static Input input;
    
    
    public static void main(String... args) throws IOException {
        getInput();
        solveA();
        solveB();
    }
    
    private static void getInput() throws IOException {
        var path = AOC2026.getPath(day, test);
        var list = Files.readAllLines(path);
        input = Input.of(list);
    }
    
    private static void solveA() {
        
        var start = (int)input.start();
        var eind = start + (int)input.length();
        for (int i = start; i < eind; i++) {
            System.out.print(getChar(i));
        }
        System.out.println("");
    }
    
    private static void solveB() {
        var start = input.start() + 100000000000000L;
        var eind = start + input.length();
        for (var i = start; i < eind; i++) {
            System.out.print(getChar(i));
        }
        System.out.println("");
    }
    
    private static char getChar(long nr) {
        var delta = input.seed().length();
        while (nr > input.seed().length()) {
            nr -= delta;
            var layer = getLayer(nr);
            var index = nr - getTotalIndexUpToLayer(layer - 1);
            nr = 2 * layer - index;
        }
        var result = input.seed().charAt((int)nr - 1);
        return result;
    }
    
    private static long getLayer(long n) {
        var result = Math.ceil((Math.sqrt(1 + 8 * n) - 1) / 2);
        return (long)result;
    }
    
    private static long getTotalIndexUpToLayer(long layer) {
        var result = layer * (layer + 1) / 2;
        return result;
    }
}

record Input(String seed, long start, long length) {
    public static Input of(List<String> list) {
        var s = list.get(0).split(": ")[1];
        var st = Long.parseLong(list.get(1).split(": ")[1]);
        var l = Long.parseLong(list.get(2).split(": ")[1]);
        return new Input(s, st, l);
    }
}
