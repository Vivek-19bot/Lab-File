class Area{
    void area(int side){
        int squareArea = side*side;
        System.out.println("Area of Square: "+squareArea);

    }
    void area(int lenght, int breadth){
        int rectangleArea = lenght*breadth;
        System.out.println("Area of Rectangle: "+rectangleArea);

    }
    void area(double radius){
        double circleArea = 3.14*radius*radius;
        System.out.println("Area of Circle: "+circleArea);
    }

    public static void main(String[] args) {
        Area obj = new Area();
        obj.area(5);
        obj.area(4, 6);
        obj.area(3.5);
    }
}