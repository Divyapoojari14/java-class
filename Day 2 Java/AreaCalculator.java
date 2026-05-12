class AreaCalculator {
    static int area(int side) {
        return side * side;
    }
    static int area(int length, int breadth) {
        return length * breadth;
    }
    public static void main(String[] args) {


        int squareArea = area(5);
        System.out.println("Area of Square: " + squareArea);

        // Calling rectangle area method
        int rectangleArea = area(6, 4);
        System.out.println("Area of Rectangle: " + rectangleArea);
    }
}