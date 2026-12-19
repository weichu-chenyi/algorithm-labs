package tools;

import java.util.Arrays;
import java.util.Scanner;


class MyStack {
    private static final int DEFAULT_SIZE = 10;
    private int[] stack;
    private int size;

    public MyStack() {
        stack = new int[DEFAULT_SIZE];
        size = 0;
    }

    public void push(int item) {
        if (size == stack.length) {
            grow();
        }
        stack[size++] = item;
    }

    private void grow() {
        int newSize = stack.length + stack.length >>> 1;
        stack = Arrays.copyOf(stack, newSize);
    }

    public int pop() {
        if (size == 0) {
            return -1;
        }
        return stack[--size];
    }

    public int peek() {
        if (size == 0) {
            return -1;
        }
        return stack[size - 1];
    }
}

public class Main {
    //将非负十进制整数转换成二进制整数
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (n == 0) {
            System.out.println(0);
            return;
        }
        MyStack stack = new MyStack();
        while (n != 0) {
            int remainder = n % 2;
            int divisor = n / 2;
            stack.push(remainder);
            n = divisor;
        }
        while (stack.peek() != -1) {
            System.out.print(stack.pop());
        }
    }
}
