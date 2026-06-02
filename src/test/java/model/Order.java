package model;

public class Order {
    private String firstName = "Ivan";
    private String lastName = "Ivanov";
    private String address = "Moscow";
    private int metroStation = 4;
    private String phone = "+79999999999";
    private int rentTime = 5;
    private String deliveryDate = "2026-06-10";
    private String comment = "test order";
    private String[] color;

    public Order(String[] color) {
        this.color = color;
    }
}