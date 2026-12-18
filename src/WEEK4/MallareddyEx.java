package WEEK4;
class Mallareddy{
    int id;
    String sname;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getSname() {
        return sname;
    }

    public void setSname(String sname) {
        this.sname = sname;
    }

    public Mallareddy(int id, String sname) {
        this.id = id;
        this.sname = sname;
    }
}

public class MallareddyEx {
    public static void main(String[] args) {
        Mallareddy obj=new Mallareddy(101,"bhavani");
        System.out.println(obj.getId());
        System.out.println(obj.getSname());

    }
}
