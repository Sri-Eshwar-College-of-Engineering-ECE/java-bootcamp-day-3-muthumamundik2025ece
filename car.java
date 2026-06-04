class Car {
    String brand;
    double price;
    static String company = "ABC Motors";
    Car(String brand, double price) {
        this.brand = brand;
        this.price = price;
    }
    void display() {
        System.out.println("Company: " + company + ", Brand: " + brand + ", Price: " + price);
    }
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 20000);
        Car c2 = new Car("Honda", 25000);
        Car c3 = new Car("Ford", 30000);
        c1.display();
        c2.display();
        c3.display();
    }
}
