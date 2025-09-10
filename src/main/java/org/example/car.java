package org.example;

public class car {
    private final String brand;
    private final String model;
    private final int year;
    private final String color;
    private final boolean automatic;

    private car(Builder builder) {
        this.brand = builder.brand;
        this.model = builder.model;
        this.year = builder.year;
        this.color = builder.color;
        this. automatic =builder.automatic;
    }

    public static class Builder {
        private String brand;
        private String model;
        private int year;
        private String color;
        private boolean automatic;

        public Builder brand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder model(String model) {
            this.model = model;
            return this;
        }

        public Builder year(int year) {
            this.year = year;
            return this;
        }

        public Builder color(String color) {
            this.color = color;
            return this;
        }

        public Builder automatic(boolean automatic) {
            this.automatic = automatic;
            return this;
        }

        public car build() {
            return new car(this);
        }
    }

    @Override
    public String toString() {
        return brand + " " + model + " (" + year + ") " + color + ", transmission: " + (automatic ? "Automatic" : "Manual");
    }

}
