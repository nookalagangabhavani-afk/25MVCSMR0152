package WEEK4;
class branch1 {
    String name;
    int pricepercup;
    int cupsold;
    int employee;

    public branch1(String name, int pricepercup, int cupsold, int employee) {
        this.name = name;
        this.pricepercup = pricepercup;
        this.cupsold = cupsold;
        this.employee = employee;
    }
}

    public class TeaStall {
        public static void main(String[] args) {
            branch1 obj = new branch1("ligampally", 101, 50, 1);
            System.out.println(obj.name);
            System.out.println(obj.pricepercup);
            System.out.println(obj.cupsold);
            System.out.println(obj.employee);
        }
    }

//        String branchname = "begumpet";
//        int pricepercup = 10;
//        int cupssold = 20;
//        int employee = 2;
//
//        System.out.println(branchname);
//        System.out.println(pricepercup);
//        System.out.println(cupssold);
//        System.out.println(employee);
//
//        String branchname2 = "ligampally";
//        int pricepercup2 = 10;
//        int cupssold2 = 20;
//        int employee2 = 2;
//
//        System.out.println("branchname:"+branchname2);
//        System.out.println("pricepercup:"+pricepercup2);
//        System.out.println("cupssold:"+cupssold2);
//        System.out.println("employee:"+employee2);
//    }
//}
