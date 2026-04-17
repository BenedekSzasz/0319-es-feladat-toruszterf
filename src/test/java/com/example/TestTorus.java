/*
* File: TesTorus.java
* Author: Szász Benedek
* Copyright: 2026, Szász Benedek
* Group: Szoft I N
* Date: 2026-04-17
* Github: https://github.com/BenedekSzasz/
* Licenc: MIT
*/


package com.example;

import java.util.InputMismatchException;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestTorus {
    @Test
    public void testCalcVolume_30_35(){
        // Assert.assertTrue(true);
        double expected = 621785.07;
        double actual = Torus.calcVolume(30, 35);
        Assert.assertEquals(actual, expected, 0.1);
    }
    @Test
    public void testCalcVolume_12_47(){
        // Assert.assertTrue(true);
        double expected = 133594.96;
        double actual = Torus.calcVolume(12, 47);
        Assert.assertEquals(actual, expected, 0.1);
    }
    @Test
    public void testCalcVolume_1_35(){
        // Assert.assertTrue(true);
        double expected = 690.87;
        double actual = Torus.calcVolume(1, 35);
        Assert.assertEquals(actual, expected, 0.1);
    }

    @Test(expectedExceptions = InputMismatchException.class)
    public void testcalcVolume_0_35(){
        Torus.calcVolume(0, 35);
    }
    @Test(expectedExceptions = InputMismatchException.class)
    public void testcalcVolume_neg20_35(){
        Torus.calcVolume(-20, 35);
    }
    @Test(expectedExceptions = InputMismatchException.class)
    public void testcalcVolume_30_0(){
        Torus.calcVolume(30, 0);
    }
}
