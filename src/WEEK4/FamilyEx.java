package WEEK4;
class Grandma{
    void cute(){
        System.out.println("cutie");
    }
}
class Mother extends Grandma{

}
class varsha extends Mother{
    void cute(){
        System.out.println("more cuteness");
    }
}
public class FamilyEx {
    public static void main(String[] args) {
        varsha obj = new varsha();
        obj.cute();


    }

}
