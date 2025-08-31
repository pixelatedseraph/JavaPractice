package OOP;
/* Runtime polymorphism (Method Overriding) happens at runtime */
/* the subclass will override the method which it derived from superclass */
/* JVM which method to execute based on object type not reference type */
/* */

class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal{
    @Override
    void sound(){
        System.out.println("Dog says woof");
    }
}

class Cat extends Animal{
    @Override
    void sound(){
        System.out.println("Cat says meow");
    }
}
//now lets use interface
interface Shape{
    double area();
}

class Circle implements Shape{
    double radius;
    Circle(int r){
        radius = r;
    }
    public double area() {
        return 3.14 * radius * radius;
    }
}

class Square implements Shape{
    int side;
    Square(int len){
        side = len;
    }
    public double area() {
        return side * side;
    }
}
/* covariant return types */
/* when you override a method in subclass ,you can also override the return  type of that method*/
/* this is called covariant return types */
/* note it only works for methods returning reference types (classes and interfaces) */
/* lets play with it now */

/* define a contract */
interface Car{
    Car produce();
}

class Subaru implements  Car{
    public Subaru produce() {  // you have just changed the return type of produce method from Car -> Subaru
        return new Subaru();
    }
}

class Buggati implements Car{
    public Buggati produce(){
        return new Buggati();
    }
}

public class RunTimePolymorphism {
    public static void main(String[] args) {
        Animal a1 = new Animal(); // depends on the type of object not the reference
        Animal a2 = new Dog();
//        Animal a3 = new Cat();
//        Shape s1 = new Circle(4);
//        Shape s2 = new Square(4);
//        a1.sound();
//        a2.sound();
//        a3.sound();
//        System.out.println(s2.area())/**/;
//        System.out.println(s1.area());
          Car c1 = new Subaru();
          Car newc1 = c1.produce(); // returns subaru but stored in Car
          Buggati c2 = new Buggati();
          Buggati newc2 = c2.produce() ; // returns Buggati

    }
}
