package ch07.debate;

import java.util.Stack;

public class StackSurprise {
    public static void main(String[] args) {
        Stack<String> plates = new Stack<>();
        plates.push("bottom");
        plates.push("middle");
        plates.push("top");

        plates.remove(0);
        plates.add(1, "sneaked in");

        System.out.println(plates);
        System.out.println(plates.pop());
    }
}
