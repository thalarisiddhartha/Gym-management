import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        GymManagement gym=new GymManagement();
        int choice;
        do{
            System.out.println("\n===== GYM MANAGEMENT =====");
            System.out.println("1.Add Member");
            System.out.println("2.View Membership Plans");
            System.out.println("3.Renew Membership");
            System.out.println("4.Display Members");
            System.out.println("5.Exit");
            System.out.println("Enter Choice : ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    gym.addMember();
                    break;
                case 2:
                    gym.viewPlans();
                   break;
                case 3:
                    gym.renewMembership();
                    break;
                case 4:
                    gym.displayMembers();
                    break;
                case 5:
                    System.out.println("Thank You");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }

        }while(choice!=5);
        sc.close();
    }
}