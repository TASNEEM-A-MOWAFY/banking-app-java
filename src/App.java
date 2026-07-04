import java.util.Scanner;

public class App {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) throws Exception {
        int choice;
        double balance = 0;
        Boolean isrunning = true;

        while (isrunning) {
            
            System.out.println("****************");
            System.out.println("BANKING PROGRAM");
            System.out.println("****************");
            System.out.println("1.  SHOW BALANCE");
            System.out.println("2.  DEPOSIT");
            System.out.println("3.  WITHDRAW");
            System.out.println("4.  EXIT");
            System.out.println("****************");



            System.out.print("Enter your Choice (1-4): ");
            choice = sc.nextInt();
            
            switch (choice) {
                case 1:
                    ShowBalance(balance);
                    break;
                case 2:
                System.out.print("Enter Amount Of Money: ");
                balance+=deposit();
                    break;
                case 3:
                System.out.print("Enter Amount Of Money: ");
                balance-=withdraw(balance);
                    break;
                case 4:
                    isrunning = false;
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }

        }
        System.out.println("THANK YOU FOR USING OUR BANK! HAVE A WONDERFUL DAY!");
  




        sc.close();
}
static void ShowBalance(double balance){
    System.out.println("****************");
    System.out.printf("$%.2f\n", balance);

}

static double deposit(){
    double amount = 0;
    amount = sc.nextDouble();
    if (amount < 0 ) {
        System.out.println("AMOUNT CAN'T BE NEGATIVE");
        return 0;
    }
     else{
        return amount;
    }
}

static double withdraw(double balance){
    double amount = 0;
    amount = sc.nextDouble();
    if (amount > balance ) {
        System.out.println("INSUFFICIENT FUNDS!");
        return 0;
    }
    else if (amount < 0 ){
        System.out.println("AMOUNT CAN'T BE NEGATIVE");
        return 0;
    }
    else {
        return amount;
    }

}

}
