package OOP;
import java.util.*;
/* why generics? because they solve ugly object casts and make the code type safe */
/* example without generics
   List l1 = new ArrayList();
    l1.add("hello");
    String s = (String) l1.get(0) // cast required , yuck!
 */

public class Generics {
    List<String> l1 = new ArrayList<>();
    public Generics(){
        l1.add("hello");
        String S = l1.getFirst();
        System.out.println(S);
    }

    public static void main(String[] args) {
        new Generics();
    }
}
