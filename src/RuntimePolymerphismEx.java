

class SnehaDad{
    void laddu(){
        System.out.println("SnehaDad Won");
    }
}
class Sneha extends SnehaDad{
    void laddu(){
        System.out.println("Sneha Won");
    }
    void jumka(){
        System.out.println("lakme jumka");
    }

}
public class RuntimePolymerphismEx {
    public static void main(String[] args) {
//        Sneha obj1=new Sneha();
//        SnehaDad obj=new SnehaDad();
//        SnehaDad obj=new Sneha();
//        obj.laddu();
        Sneha obj2=new Sneha();
        obj2.jumka();



    }
}
