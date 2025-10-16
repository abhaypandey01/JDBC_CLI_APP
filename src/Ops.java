import java.util.Scanner;

public class Ops {
    static  Scanner sc=new Scanner(System.in);
    public static void start(){
        while(true){
            System.out.println("Select options from below: ");
            System.out.println("1. Insert Student\n2. Search by Rollno\n3.View All\n4.Delete by rollno\n5.Update by rollno\n6.Exit");
            int i=sc.nextInt();
            sc.nextLine();
            if(i==1){
                DBop.insert();
            }
            else if(i==2){
                System.out.println("enter id:");
                int id=sc.nextInt();
                sc.nextLine();
                DBop.select(id);
            }
            else if(i==3){
                DBop.select();
            }
            else if(i==4){
                System.out.println("enter id:");
                int id=sc.nextInt();
                sc.nextLine();
                DBop.delete(id);
            }else if(i==5){
                System.out.println("enter id:");
                int id=sc.nextInt();
                sc.nextLine();
                DBop.update(id);
            }else{
                break;
            }
        }
    }
}
