package com.moklyak;

import com.moklyak.figures2d.*;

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

        writeData(circle, System.out);
        writeData(rectangle, System.out);
        writeData(triangleAllSides, System.out);
        writeData(triangleTwoSidesDegree, System.out);
        writeData(triangleTwoSidesRad, System.out);
        writeData(triangleOneSideDegree, System.out);
        writeData(triangleOneSideRad, System.out);

        try {
            Triangle.createFromThreeSides(BigDecimal.valueOf(1), BigDecimal.valueOf(1), BigDecimal.valueOf(5));
        } catch (IllegalArgumentException exception){
            System.out.println("yep, last one is illegal");
        }
    }

    private static void writeData(Figure2D figure, OutputStream outputStream) throws IOException {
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
}