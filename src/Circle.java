public class Circle {
    int r1;
    double a1 = 3.146;

    Circle() {
        r1 = 1;
    }

    Circle(int r) {
        r1 = r;
    }

    double area() {
        return (a1 * r1 * r1);
    }

    double Circumference() {
        return 2 * a1 * r1;
    }


    void display() {
        System.out.println("Circle:");
        System.out.println("Radius: " + r1);
        System.out.println("Area = " + area());
        System.out.println("Circumference = " + Circumference());
    }
}
