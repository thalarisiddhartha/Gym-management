public class Member {
    private  int id;
    private  String name;
    private int age;
    private String plan;
    private int months;
    public Member(int id, String name,int age,String plan, int months) {
        this.id = id;
        this.name = name;
        this.age=age;
        this.plan = plan;
        this.months = months;
    }
    public int getId() {
        return id;
    }
    public void renewPlan(int extraMonths) {
        months = months + extraMonths;
    }
    public void display() {
        System.out.println("-------------------------");
        System.out.println("Member ID : " + id);
        System.out.println("Name      : " + name);
        System.out.println("Age       : " + age);
        System.out.println("Plan      : " + plan);
        System.out.println("Months    : " + months);
    }
}