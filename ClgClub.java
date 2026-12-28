import java.util.ArrayList;
import java.util.Scanner;

class Member {
    private String rollId;
    private String fullName;
    private String branch;

    public Member(String rollId, String fullName, String branch) {
        this.rollId = rollId;
        this.fullName = fullName;
        this.branch = branch;
    }

    public String getRollId() {
        return rollId; }

    public String getFullName() {
        return fullName;
    }

    public String getBranch() {
        return branch; }

    public String roleTitle() {
        return "Normal Member";  }

    public String workDetails() {
        return "Attends club meetings and help in small tasks.";
    }

    public boolean allowFund() {
        return false;
    }

    public void displayRow() {
        System.out.println("ID: " + rollId + " | Name: " + fullName + " (" + branch + ") -> " + roleTitle());
        System.out.println("   Work: " + workDetails());

      System.out.println("   Fund Aproval Access: " + (allowFund() ? "Allowed" : "Not Allowed"));
    }
}

class President extends Member {

    private int batchYear;

    public President(String rollId, String fullName, String branch, int batchYear) {
        super(rollId, fullName, branch);
        this.batchYear = batchYear;
    }

    public int getBatchYear() {
        return batchYear;
    }

    @Override
    public String roleTitle() {
        return "President - Batch " + batchYear;
    }

    @Override
    public String workDetails() {
        return "Handles whole club, takes final decision and approve funds."; }

    @Override
    public boolean allowFund() {
        return true; }
}

class Treasurer extends Member {

    private double cashInHand;

    public Treasurer(String rollId, String fullName, String branch, double cashInHand) {
        super(rollId, fullName, branch);
        this.cashInHand = cashInHand; }

    public double getCashInHand() {
        return cashInHand;
    }

    @Override
    public String roleTitle() {
        return "Treasurer";
    }

    @Override
    public String workDetails() {
        return "Manages bills and keep track of club money (Rs " + cashInHand + ").";  }

    @Override
    public boolean allowFund() {
        return true;
    }
}

class Volunteer extends Member {

    private String wing;

    public Volunteer(String rollId, String fullName, String branch, String wing) {
        super(rollId, fullName, branch);
        this.wing = wing;  }

    public String getWing() {
        return wing;
    }

    @Override
    public String roleTitle() {
        return "Volunteer [" + wing + "]"; }

    @Override
    public String workDetails() {
        return "Help in event setup, crowd manag and desk works.";
    }
}

public class ClgClub {
    public static void main(String[] args) {
        Scanner inp = new Scanner(System.in);
        ArrayList<Member> clubData = new ArrayList<>();

        clubData.add(new President("M01", "Krishna Kulkarni", "COMPS", 2028));
        clubData.add(new Treasurer("M02", "Neha Sharma", "IT", 14500.0));
        clubData.add(new Volunteer("M03", "Karan Jhadav", "EXTC", "Event"));

        boolean loopFlag = true;
        System.out.println("--- Welcom to Clg Club Manager ---");

        while (loopFlag) {
            System.out.println("\n1. Show all membrs summary");
            System.out.println("2. Add new membr");
            System.out.println("3. Delet membr by id");
            System.out.println("4. Check fund aproval access");
            System.out.println("5. Quit app");
            System.out.print("Enter your choise: ");

            String ch = inp.nextLine().trim();

            switch (ch) {
                case "1":
                    if (clubData.size() == 0) {
                        System.out.println("List is empty right now.");
                    } else {
                        System.out.println("\nTotal Membrs: " + clubData.size());
                        for (int i = 0; i < clubData.size(); i++) {
                            clubData.get(i).displayRow();
                        }
                    }
                    break;

                case "2":
                    insertNew(inp, clubData);
                    break;

                case "3":
                    System.out.print("Type id to delet: ");
                    String delId = inp.nextLine().trim();
                    boolean found = false;
                    for (int i = 0; i < clubData.size(); i++) {
                        if (clubData.get(i).getRollId().equalsIgnoreCase(delId)) {
                            System.out.println("Deleted membr: " + clubData.get(i).getFullName());
                            clubData.remove(i);
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println("No membr found with this id.");
                    }
                    break;

                case "4":
                    System.out.print("Enter id to check fund permission: ");
                    String chkId = inp.nextLine().trim();
                    boolean idMatch = false;
                    for (Member item : clubData) {
                        if (item.getRollId().equalsIgnoreCase(chkId)) {

                            idMatch = true;
                            if (item.allowFund()) {
                                System.out.println("Yes, " + item.getFullName() + " (" + item.roleTitle() + ") can approve fund.");
                            } else {

                                System.out.println("No, " + item.getFullName() + " (" + item.roleTitle() + ") dont have fund permission.");
                            }
                            break;
                        }
                    }
                    if (!idMatch) {
                        System.out.println("Id not matching any membr.");
                    }
                    break;

                case "5":
                    loopFlag = false;
                    System.out.println("Exiting program, bye!");
                    break;

                default:
                    System.out.println("Wrong choise, enter number 1 to 5 only.");
            }
        }

        inp.close();
    }

    static void insertNew(Scanner inp, ArrayList<Member> clubData) {
        System.out.println("Pick role -> 1: President, 2: Treasurer, 3: Volunteer");

        System.out.print("Role no: ");

        String rNo = inp.nextLine().trim();

        System.out.print("Enter new id (like M04): ");

        String newId = inp.nextLine().trim();

        for (Member x : clubData) {
            if (x.getRollId().equalsIgnoreCase(newId)) {

                System.out.println("This id is already taken!");
           return;}  }

        System.out.print("Enter student name: ");
        String sName = inp.nextLine().trim();

        System.out.print("Enter branch: ");

        String br = inp.nextLine().trim();

        if (rNo.equals("1")) {

            System.out.print("Enter batch year: ");
            int yr = 2026;
            try {
                yr = Integer.parseInt(inp.nextLine().trim());
         } catch (Exception e) {
                System.out.println("Invalid year entered, setting 2026.");  }
            clubData.add(new President(newId, sName, br, yr));
            System.out.println("Membr added succesfully!");
        } else if (rNo.equals("2")) {
            System.out.print("Enter club cash amount: ");
            double money = 0;
            try {
                money = Double.parseDouble(inp.nextLine().trim());
            } catch (Exception e) {
                System.out.println("Wrong amount entered, setting 0.");
            }
            clubData.add(new Treasurer(newId, sName, br, money));

            System.out.println("Membr added succesfully!");

        } else if (rNo.equals("3")) {
            System.out.print("Enter team wing (like Design/Tech): ");

            String wg = inp.nextLine().trim();

            clubData.add(new Volunteer(newId, sName, br, wg));

            System.out.println("Membr added succesfully!");
        } else {
            System.out.println("Invalid role no selected."); } }
}