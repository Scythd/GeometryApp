package com.moklyak;

import com.moklyak.figures2d.*;
import com.moklyak.figures3d.*;

import java.io.IOException;
import java.io.OutputStream;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;


public class Main {
    public static void main(String[] args) throws IOException {
        Circle circle = Circle.createFromRadius(BigDecimal.valueOf(2));
        Rectangle rectangle = Rectangle.createFromSides(BigDecimal.valueOf(3), BigDecimal.valueOf(4));
        Triangle triangleAllSides = Triangle.createFromThreeSides(BigDecimal.valueOf(3), BigDecimal.valueOf(4), BigDecimal.valueOf(5));
        Triangle triangleTwoSidesDegree = Triangle.createFromDegreeAngleAndSides(BigDecimal.valueOf(57.2958), BigDecimal.valueOf(4), BigDecimal.valueOf(5));
        Triangle triangleTwoSidesRad = Triangle.createFromRadAngleAndSides(BigDecimal.ONE, BigDecimal.valueOf(4), BigDecimal.valueOf(5));
        Triangle triangleOneSideDegree = Triangle.createFromDegreeAnglesAndSide(BigDecimal.valueOf(57.2958), BigDecimal.valueOf(57.2958), BigDecimal.valueOf(5));
        Triangle triangleOneSideRad = Triangle.createFromRadAnglesAndSide(BigDecimal.ONE, BigDecimal.ONE, BigDecimal.valueOf(5));

        writeData2d(circle, System.out);
        writeData2d(rectangle, System.out);
        writeData2d(triangleAllSides, System.out);
        writeData2d(triangleTwoSidesDegree, System.out);
        writeData2d(triangleTwoSidesRad, System.out);
        writeData2d(triangleOneSideDegree, System.out);
        writeData2d(triangleOneSideRad, System.out);

        try {
            Triangle.createFromThreeSides(BigDecimal.valueOf(1), BigDecimal.valueOf(1), BigDecimal.valueOf(5));
        } catch (IllegalArgumentException exception){
            System.out.println("yep, last one is illegal");
        }

        System.out.printf("Circle sector of 90 degree is %s\n", GeometryUtils.getSectorDegreeAngle(circle, BigDecimal.valueOf(90)).toString());
        System.out.printf("Circle sector of PI/2 rads is %s\n", GeometryUtils.getSectorRadAngle(circle, Figure2D.PI.divide(BigDecimal.valueOf(2), Figure2D.MATH_CONTEXT)).toString());
        GeometryUtils.TriangleAngles angles = GeometryUtils.getAnglesForTriangle(triangleOneSideRad);
        System.out.print("Triangle angles in rads from created of 1 rad, 1 rad ans side (so third should be around 1.14) \n");
        System.out.printf("Triangle angles actual %s, %s, %s\n", angles.getRadAngleA(), angles.getRadAngleB(), angles.getRadAngleC());
        System.out.printf("Rectangle diagonal is %s\n", GeometryUtils.getRactangleDiagonal(rectangle));

        System.out.printf("Circle arc of 90 degree is %s\n", GeometryUtils.getArcDegreeAngle(circle, BigDecimal.valueOf(90)).toString());
        System.out.printf("Circle arc of PI/2 rads is %s\n", GeometryUtils.getArcRadAngle(circle, Figure2D.PI.divide(BigDecimal.valueOf(2), Figure2D.MATH_CONTEXT)).toString());


        Sphere sphere = Sphere.createFromRadius(BigDecimal.valueOf(3));
        Pyramid pyramid = Pyramid.createFromHeightAndBase(BigDecimal.valueOf(5), rectangle);
        Cube cube = Cube.createFromSide(BigDecimal.valueOf(3));
        writeData3d(sphere, System.out);
        writeData3d(pyramid, System.out);
        writeData3d(cube, System.out);

        Cuboid cuboid = Cuboid.createFromSides(BigDecimal.valueOf(3), BigDecimal.valueOf(4), BigDecimal.valueOf(5));
        writeData3d(cuboid, System.out);
    }

    private static void writeData2d(Figure2D figure, OutputStream outputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Figure is ")
                .append(figure.toString())
                .append("; it's perimeter is ")
                .append(figure.getPerimeter())
                .append("; it's square is ")
                .append(figure.getSquare())
                .append(".\n");
        outputStream.write(sb.toString().getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
    }

    private static void writeData3d(Figure3D figure, OutputStream outputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        sb.append("Figure is ")
                .append(figure.toString())
                .append("; it's volume is ")
                .append(figure.getVolume())
                .append(".\n");
        outputStream.write(sb.toString().getBytes(StandardCharsets.UTF_8));
        outputStream.flush();
    }
}