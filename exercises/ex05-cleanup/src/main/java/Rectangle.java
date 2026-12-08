public class Rectangle {
    private double width;
    private double height;

    public Rectangle(double w, double h) {
        this.width = w;
        this.height = h;
    }

    public double area() {
        return width * height;
    }

    /**
     * Scales the width and height of the rectangle by a factor of {@code factor}.
     * Returns nothing because the attributes of the rectangle are directly modified.
     *
     * @param factor the value to increase the rectangle by
     */
    public void scale(double factor) {
      width = width * factor;
      height = height * factor;
    }

    /**
     * Returns if another rectangle {@code other} has less area.
     *
     * @param other a different rectangle
     */
    public boolean isLargerThan(Rectangle other){
        return area() > other.area();
    }
}
