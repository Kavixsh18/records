package com.mycompany.addressing;
import java.util.*;

// Record to store dimension-based values
record DimensionData(List<Integer> values) {}

public class Addressing {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("-----Address Calculator-----");

        // Number of Dimensions
        System.out.print("Enter the number of Dimensions: ");
        int dimensions = scanner.nextInt();

        // Base or Alpha
        System.out.print("Enter base or alpha: ");
        int base = scanner.nextInt();

        // Element Size
        System.out.print("Enter element size: ");
        int elementSize = scanner.nextInt();

        // Upper Bounds
        System.out.println("\n-----Upper Bounds-----");
        List<Integer> upperBoundsList = new ArrayList<>();
        for (int i = 0; i < dimensions; i++) {
            System.out.print("Enter upper bounds at dimension " + i + ": ");
            upperBoundsList.add(scanner.nextInt());
        }
        DimensionData upperBounds = new DimensionData(upperBoundsList);

        // Target Element
        System.out.println("\n-----Target Element-----");
        List<Integer> targetElementList = new ArrayList<>();
        for (int i = 0; i < dimensions; i++) {
            System.out.print("Enter target element at dimension " + i + ": ");
            targetElementList.add(scanner.nextInt());
        }
        DimensionData targetElement = new DimensionData(targetElementList);

        // Row-Major Address Calculation
        int offset = 0;

        for (int i = 0; i < dimensions; i++) {
            int multiplier = 1;
            for (int j = i + 1; j < dimensions; j++) {
                multiplier *= upperBounds.values().get(j);
            }
            offset += targetElement.values().get(i) * multiplier;
        }

        int address = base + (offset * elementSize);

        System.out.println("\nAddress is: " + address);

        scanner.close();
    }
}