package org.example.pojoa.Ej2.model;

import java.util.Objects;

public class Vehicle {

    private VehicleType type;
    private String velocity;
    private String color;
    private String tuition;

    public Vehicle(VehicleType type, String tuition, String velocity, String color) {
        this.type = type;
        this.tuition = tuition;
        this.velocity = velocity;
        this.color = color;
    }

    public VehicleType getType() {
        return type;
    }

    public void setType(VehicleType type) {
        this.type = type;
    }

    public String getVelocity() {
        return velocity;
    }

    public void setVelocity(String velocity) {
        this.velocity = velocity;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getTuition() {
        return tuition;
    }

    public void setTuition(String tuition) {
        this.tuition = tuition;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicle vehicle = (Vehicle) o;
        return type == vehicle.type && Objects.equals(velocity, vehicle.velocity) && Objects.equals(color, vehicle.color) && Objects.equals(tuition, vehicle.tuition);
    }

    @Override
    public int hashCode() {
        return Objects.hash(type, velocity, color, tuition);
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "type=" + type +
                ", velocity='" + velocity + '\'' +
                ", color='" + color + '\'' +
                ", tuition='" + tuition + '\'' +
                '}';
    }
}

