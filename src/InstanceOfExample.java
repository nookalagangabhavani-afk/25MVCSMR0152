class Ammama{

}
class Amma extends Ammama{

}
class son extends Amma{

}
public class InstanceOfExample {
    public static void main(String[] args) {

        son obj=new son();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof Ammama);
        System.out.println(obj instanceof Amma);

        Ammama obj1=new Ammama();
        System.out.println();
        System.out.println(obj instanceof son);
        System.out.println(obj instanceof Ammama);
        System.out.println(obj instanceof Amma);



    }
}
/*
instance is an operator used to check whether an object belongs to a particular class,subclass,or implements a particular interface

instance of checks the actual object type,
not just the reference variable type.
 */
