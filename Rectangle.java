public class Rectangle {
    // Integer instance variables
    private int width;
    private int height;
    private int area;
    private int perimeter;

    // Overridden default constructor setting variables to zero
    public Rectangle() {
        this.width = 0;
        this.height = 0;
        this.area = 0;
        this.perimeter = 0;
    }

    // Parameterized constructor for width and height, setting area and perimeter to zero
    public Rectangle(int width, int height) {
        this.width = width;
        this.height = height;
        this.area = 0;
        this.perimeter = 0;
    }

    // (i.) Mutator method for width
    public void setWidth(int width) {
        this.width = width;
    }

    // (ii.) Mutator method for height
    public void setHeight(int height) {
        this.height = height;
    }

    // (iii.) Accessor method for area
    public int getArea() {
        return area;
    }

    // (iv.) Accessor method for perimeter
    public int getPerimeter() {
        return perimeter;
    }

    // Custom method (i.): Computes area without returning a value
    public void computeArea() {
        this.area = width * height;
    }

    // Custom method (ii.): Computes perimeter without returning a value
    public void computePerimeter() {
        this.perimeter = 2 * (width + height);
    }
}public class TestRectangle {
    public static void main(String[] args) {
        // Declare rect1 using the overridden default constructor
        Rectangle rect1 = new Rectangle();
        
        // Declare rect2 using the parameterized constructor (width = 10, height = 5)
        Rectangle rect2 = new Rectangle(10, 5);

        // Assign width of 100 and height of 25 to rect1
        rect1.setWidth(100);
        rect1.setHeight(25);

        // Compute area and perimeter for both rectangles
        rect1.computeArea();
        rect1.computePerimeter();

        rect2.computeArea();
        rect2.computePerimeter();

        // Display the area and perimeter of each rectangle
        System.out.println("Rectangle 1:");
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());
        System.out.println("--------------------");

        System.out.println("Rectangle 2:");
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());
    }
}
