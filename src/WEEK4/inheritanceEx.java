package WEEK4;
class BhavaniDad{
    int height(){
        return 510;
    }
}
class Bhavani extends BhavaniDad{
    int height(){
        return 6;
    }

}
public class inheritanceEx {
    public static void main(String[] args) {
        Bhavani obj = new Bhavani();
        System.out.println(obj.height());

    }
}
/*
inheritance
acquiring properties &methods from 1 class to another class
total 5
multi level
hierarchial
java doesnot support multiple&hybrid
 */
