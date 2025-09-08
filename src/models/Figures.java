package models;

public class Figures {
    private int[] coordinates;
    private String name;
    private String color;

    public Figures(int[] coordinates, String image, String color) {
        this.coordinates = coordinates;
        this.name = image;
        this.color = color;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("Фигура: ");
        builder.append(name);
        builder.append("\nКоординаты: ");
        builder.append(coordinates[0]);
        builder.append(" ");
        builder.append(coordinates[1]);
        builder.append("\nЦвет фигуры: ");
        builder.append(color);

        return builder.toString();
    }

    public void getCoordinates() {
        StringBuilder coordinatesToString = new StringBuilder("Координаты: ");
        coordinatesToString.append(coordinates[0]);
        coordinatesToString.append(" ");
        coordinatesToString.append(coordinates[1]);

        System.out.println(coordinatesToString);
    }

    public void move() {
        coordinates[1] = coordinates[1] + 1;
    }
}