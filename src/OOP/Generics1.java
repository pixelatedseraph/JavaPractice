package OOP;
// generic class example
class Box<T> {
    private T value;
    public void set (T value){
        this.value = value;
    }
    public T get (){
        return value;
    }
}
public class Generics1 {
    public static void main(String[] args) {
        Box<Integer> b1 = new Box<>();
        b1.set(42);
        Integer x = b1.get();
        System.out.println(x);
    }
}
