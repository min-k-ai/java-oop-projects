public class DecorateARoom {
    // Instance variables
    private double length;
    private double width;
    private double height;
    private double windowArea;
    private double doorArea;

    // (a.) Constructor to initialize instance variables
    public DecorateARoom(double length, double width, double height, double windowArea, double doorArea) {
        this.length = length;
        this.width = width;
        this.height = height;
        this.windowArea = windowArea;
        this.doorArea = doorArea;
    }

    // (b.) Accessor (getter) methods for each attribute
    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }

    public double getWindowArea() {
        return windowArea;
    }

    public double getDoorArea() {
        return doorArea;
    }

    // (c.) Method to return the total surface area of the walls
    public double getWallSurfaceArea() {
        double grossWallArea = 2 * (length + width) * height;
        return grossWallArea - (windowArea + doorArea);
    }

    // (d.) Method to return the number of rolls of wallpaper needed
    // Roll size: 25 feet x 3 feet = 75 square feet per roll
    public int getWallpaperRollsNeeded() {
        double rollArea = 25.0 * 3.0;
        return (int) Math.ceil(getWallSurfaceArea() / rollArea);
    }

    // (e.) Method to return the number of cans of paint needed
    // 1 gallon covers 100 square feet
    public int getPaintCansNeeded() {
        double coveragePerGallon = 100.0;
        return (int) Math.ceil(getWallSurfaceArea() / coveragePerGallon);
    }
}public class TestDecorateARoom {
    public static void main(String[] args) {
        // Create a room object (e.g., 15ft long, 12ft wide, 8ft high, 30 sq ft windows, 21 sq ft door)
        DecorateARoom room = new DecorateARoom(15.0, 12.0, 8.0, 30.0, 21.0);

        // Test accessor methods
        System.out.println("Room Dimensions:");
        System.out.println("Length: " + room.getLength() + " ft");
        System.out.println("Width: " + room.getWidth() + " ft");
        System.out.println("Height: " + room.getHeight() + " ft");
        System.out.println("Window Area: " + room.getWindowArea() + " sq ft");
        System.out.println("Door Area: " + room.getDoorArea() + " sq ft");
        System.out.println("-----------------------------------");

        // Test calculation methods
        System.out.println("Total Wall Surface Area: " + room.getWallSurfaceArea() + " sq ft");
        System.out.println("Wallpaper Rolls Needed: " + room.getWallpaperRollsNeeded());
        System.out.println("Cans of Paint Needed: " + room.getPaintCansNeeded());
    }
}
