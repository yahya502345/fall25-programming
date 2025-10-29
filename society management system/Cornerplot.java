public class Cornerplot extends Plot {

    double width1;
    double width2;
    double depth;

    Cornerplot(String Id, Plottype type, double price, boolean available, Shape shape,
               double area, double width1, double width2, double depth) {

       
        super(Id, type, price * 1.08, available, shape, area);

        this.width1 = width1;
        this.width2 = width2;
        this.depth = depth;

        this.area = (width1 * depth) + (width2 * depth);
    }

    public String toString() {
        return String.format("%s %s (CORNER) %.1f %.0f %b %s",
                Id, type, area, price, available, shape);
    }
}
