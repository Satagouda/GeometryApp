package com.community;
import com.example.geometry.core.*;
import com.example.geometry.utils.GeometryUtils;
import com.example.geometry.threed.*;

public class Main {

    public static void main(String[] args) {

        Circle circle = new Circle(5);
        System.out.println("Circle area: " + circle.area());
        System.out.println("Circle perimeter: " + circle.perimeter());

        Sphere sphere = new Sphere(3);
        System.out.println("Sphere volume: " + sphere.volume());

        double meters = GeometryUtils.convertCmToMeters(250);
        System.out.println("250 cm in meters: " + meters);
    }
}