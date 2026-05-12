class Car {
    private double speed;
    public void setSpeed(double speed) {
        if (speed >= 0) {
            this.speed = speed;
        } else {
            System.out.println("Speed cannot be negative!");
        }
    }
    public double getSpeed() {
        return speed;
    }
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setSpeed(80);
        System.out.println("Car Speed: " + car1.getSpeed());
        car1.setSpeed(-50);
        System.out.println("Car Speed after invalid input: " + car1.getSpeed());
    }
}