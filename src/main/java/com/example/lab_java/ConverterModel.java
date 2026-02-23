package com.example.lab_java;

public class ConverterModel {

    public double convert(double x, String a, String b) {

        if (a.equals("cm") && b.equals("px")) {
            return x * 38;
        }
        else if (a.equals("px") && b.equals("cm")) {
            return x / 38;
        }
        else if (a.equals("dpi") && b.equals("px")) {
            return x * 2.5;
        }
        else if (a.equals("px") && b.equals("dpi")) {
            return x / 2.5;
        }
        else if (a.equals("dpi") && b.equals("cm")) {
            return x * 2.5;
        }
        else if (a.equals("cm") && b.equals("dpi")) {
            return x / 2.5;
        }
        else {
            return x;
        }
    }

    public static void main(String[] args) {
        ConverterModel m = new ConverterModel();

        double r1 = m.convert(10, "cm", "px");
        System.out.println("10 см = " + r1 + " px");

        double r2 = m.convert(100, "px", "cm");
        System.out.println("100 px = " + r2 + " см");

        if (Math.abs(r1 - 380) < 1) {
            System.out.println("Тест 1 ок");
        } else {
            System.out.println("Тест 1 не ок");
        }

        if (Math.abs(r2 - 2.6) < 0.1) {
            System.out.println("Тест 2 ок");
        } else {
            System.out.println("Тест 2 не ок");
        }
    }
}