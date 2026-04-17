/*
* File: Torus.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft I N
* Date: 2026-04-17
* Github: https://github.com/BenedekSzasz/
* Licenc: MIT
*/


package com.example;

import java.util.InputMismatchException;

public class Torus {
    public static double calcVolume(double radius, double distance) {
        if (radius <= 0 || distance <= 0) {
            throw new InputMismatchException();
        }
        double volume = 2 * Math.pow(Math.PI, 2) *
        distance * Math.pow(radius, 2);
        // return 2 * Math.PI * Math.PI * R * Math.pow(r, 2);
        return volume;
    }
}
