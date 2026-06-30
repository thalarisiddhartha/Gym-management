import java.util.ArrayList;
import java.util.Scanner;

public class GymManagement {
    ArrayList<Member> member=new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    Member members[] = new Member[20];
    int count = 0;
    // Add Member
    public void addMember() {
        System.out.print("Enter ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name : ");
        String name = sc.nextLine();
        System.out.print("Enter Age : ");
        int age = sc.nextInt();
        System.out.println("Choose Plan");
        System.out.println("1.Basic");
        System.out.println("2.Standard");
        System.out.println("3.Premium");
        int choice = sc.nextInt();
        String plan = "";
        switch(choice){

            case 1:
                plan="Basic";
                break;

            case 2:
                plan="Standard";
                break;

            case 3:
                plan="Premium";
                break;

            default:
                plan="Basic";
        }
        System.out.print("Enter Months : ");
        int months = sc.nextInt();

        members[count]=new Member(id,name,age,plan,months);

        count++;

        System.out.println("Member Added Successfully");
    }
    // Display Members
    public void displayMembers(){

        if(count==0){
            System.out.println("No Members");
            return;
        }

        for(int i=0;i<count;i++){
            members[i].display();
        }
    }
    // Membership Plans
    public void viewPlans(){
        System.out.println("===== Membership Plans =====");
        System.out.println("Basic    = Rs.1000/month");
        System.out.println("Standard = Rs.2000/month");
        System.out.println("Premium  = Rs.3000/month");
    }
    // Renew Membership
    public void renewMembership(){
        System.out.print("Enter Member ID : ");
        int id=sc.nextInt();
        boolean found=false;
        for(int i=0;i<count;i++){
            if(members[i].getId()==id){
                System.out.print("Extra Months : ");
                int extra=sc.nextInt();
                members[i].renewPlan(extra);
                System.out.println("Membership Renewed");
                found=true;
                break;
            }
        }
        if(found==false){
            System.out.println("Member Not Found");
        }
    }
}
