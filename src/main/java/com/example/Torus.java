package com.example;

public class Torus {
    public static double volume(double r, double R) {
        return 2 * Math.PI * Math.PI * R * Math.pow(r, 2);
    }
}
