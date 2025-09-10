package org.example;

public class Main {
    public static void main(String[] args) {
        org.example.car car  = new org.example.car.Builder()
                .brand("Toyota")
                .model("Camry")
                .year(2022)
                .color("Black")
                .automatic(true)
                .build();
        System.out.println(car);
    }
}