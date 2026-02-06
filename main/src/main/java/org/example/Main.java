package org.example;
public class Main {
    public static void main(String[] args) {
        System.out.println(getCategory(10));
    }
    public static String getCategory(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        else if (age > 150){
            throw new IllegalArgumentException("Люди столько не живут");
        }
        if (age < 18){
            return "ребенок";
        }
        else if (age < 65){
            return "взрослый";
        }
        else if (age > 65){
            return "пенсионер";
        }
        return "";
    }
}
