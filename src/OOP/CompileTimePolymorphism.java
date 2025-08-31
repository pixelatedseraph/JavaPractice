package OOP;
/* this code will demonstrate CompileTimePolymorphism (Method Overloading) */
/* so we look for same method called with different parameters differing either number or type */
/* polymorphism is a virtue to exhibit many forms*/
/* so the key point is compiler knows exactly which method to call via params */
class MathHelpers {
    int add(int a, int b){
        return a+b;
    }
    int add(int a, int b,int c){
        return a+b+c;
    }
    double add(double a, double b){
        return a+b;
    }
}
public class CompileTimePolymorphism {
    public static void main(String[] args) {
        MathHelpers m1 = new MathHelpers();
        int x = m1.add(2,3);
        int y = m1.add(2,3,9);
        double z = m1.add(2.3,5.2);
        System.out.println(x);
        System.out.println(y);
        System.out.println(z);
    }
}
