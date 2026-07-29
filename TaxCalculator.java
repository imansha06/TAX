import java.util.*;

public class TaxCalculator {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int mainOption = 0;

        while (mainOption != 6) {
            displayHeader();
            System.out.print("Enter an option to continue -> ");

            if (sc.hasNextInt()) {
                mainOption = sc.nextInt();

                switch (mainOption) {
                    case 1: handleWithholdingTax(sc); break;
                    case 2: handlePayableTax(sc); break;
                    case 3: handleIncomeTax(sc); break;
                    case 4: handleSSCLTax(sc); break;
                    case 5: handleLeasingPayment(sc); break;
                    case 6:
                        System.out.println("\n\tExiting program... Goodbye!");
                        break;
                    default:
                        System.out.println("\n\tInvalid option. Please try again.");
                        pause(sc);
                }
            } else {
                System.out.println("\n\tInvalid input. Please enter a number.");
                sc.next(); 
                pause(sc);
            }
        }
    }

    public static void displayHeader() {
        System.out.print("\033[H\033[2J");
        System.out.flush();

        System.out.println("			                __  _____   _______ ________");
        System.out.println("			               |  \\|      \\|       |        \\");
        System.out.println("			                \\$|  $$$$$$| $$$$$$$\\$$$$$$$$");
        System.out.println("			               |  | $$   \\$| $$__     |$$");
        System.out.println("			               | $| $$     | $$  \\    |$$");
        System.out.println("			               | $| $$   __| $$$$$    |$$");
        System.out.println("			               | $| $$__/  | $$____   |$$");
        System.out.println("			               | $$\\$$    $| $$    \\  |$$");
        System.out.println("			                \\$$ \\$$$$$$ \\$$$$$$$  \\$$");
        System.out.println();
        
        System.out.println(" _______  _______  _     _    _______  _______  _        _______  _     _  _        _______  _______  _______  _______ ");
        System.out.println("|__   __||  ___  |\\ \\   / /  |  _____||  ___  || |      |  _____|| |   | || |      |  ___  ||__   __||  ___  ||  ___  |");
        System.out.println("   | |   | |___| | \\ \\_/ /   | |      | |___| || |      | |      | |   | || |      | |___| |   | |   | |   | || |___| |");
        System.out.println("   | |   |  ___  |  > _ <    | |      |  ___  || |      | |      | |   | || |      |  ___  |   | |   | |   | ||  _  _/ ");
        System.out.println("   | |   | |   | | / / \\ \\   | |_____ | |   | || |_____ | |_____ | |___| || |_____ | |   | |   | |   | |___| || | \\ \\ ");
        System.out.println("   |_|   |_|   |_|/_/   \\_\\  |_______||_|   |_||_______||_______||_______||_______||_|   |_|   |_|   |_______||_|  \\_\\");
        System.out.println("-----------------------------------------------------------------------------------------------------------------------");
        
        System.out.println("\n    [1] Withholding Tax");
        System.out.println("    [2] Payable Tax");
        System.out.println("    [3] Income Tax");
        System.out.println("    [4] Social Security Contribution Levy (SSCL) Tax");
        System.out.println("    [5] Leasing Payment");
        System.out.println("    [6] Exit\n");
    }

    public static void handleWithholdingTax(Scanner sc) {
        char continueChoice;
        do {
            System.out.println("\n+---------------------------------------+");
            System.out.println("|            WITHHOLDING TAX            |");
            System.out.println("+---------------------------------------+");
            System.out.println("    [1] Rent Tax\n    [2] Bank Interest Tax\n    [3] Dividend Tax\n    [4] Exit");
            System.out.print("\nEnter option -> ");
            int sub = sc.nextInt();
            if (sub == 4) return;

            String label = (sub == 1) ? "Rent Tax" : (sub == 2) ? "Bank Interest Tax" : "Dividend Tax";
            System.out.println("\n--- " + label + " Calculation ---");
            System.out.print("Enter Amount : ");
            double amount = sc.nextDouble();

            if (sub == 1) { 
                if (amount > 100000) System.out.printf("Rent Tax : Rs.%.2f\n", amount * 0.10);
                else System.out.println("You don't have to pay Rent Tax.");
            } else if (sub == 2) { 
                System.out.printf("Bank Interest Tax : Rs.%.2f\n", amount * 0.05);
            } else if (sub == 3) { 
                if (amount > 100000) System.out.printf("Dividend Tax : Rs.%.2f\n", amount * 0.14);
                else System.out.println("No Dividend Tax required.");
            }

            System.out.print("\nDo you want to calculate another " + label + " (Y/N) : ");
            continueChoice = sc.next().toUpperCase().charAt(0);
        } while (continueChoice == 'Y');
    }

    public static void handlePayableTax(Scanner sc) {
        char continueChoice;
        do {
            System.out.println("\n--- Payable Tax Calculation ---");
            System.out.print("Enter monthly salary : ");
            double sal = sc.nextDouble();
            if (sal <= 100000) {
                System.out.println("No Payable Tax.");
            } else {
                double taxable = sal - 100000;
                double tax = 0;
                if (taxable > 41667) { tax += 41667 * 0.06; taxable -= 41667; } else { tax += taxable * 0.06; taxable = 0; }
                if (taxable > 41667) { tax += 41667 * 0.12; taxable -= 41667; } else { tax += taxable * 0.12; taxable = 0; }
                if (taxable > 0) { tax += taxable * 0.18; }
                System.out.printf("Total Payable Tax : Rs.%.2f\n", tax);
            }
            System.out.print("\nDo you want to calculate another Payable Tax (Y/N) : ");
            continueChoice = sc.next().toUpperCase().charAt(0);
        } while (continueChoice == 'Y');
    }

    public static void handleIncomeTax(Scanner sc) {
        char continueChoice;
        do {
            System.out.println("\n--- Income Tax Calculation ---");
            System.out.print("Enter annual income : ");
            double annual = sc.nextDouble();
            if (annual <= 1200000) System.out.println("No Income Tax.");
            else System.out.printf("Income Tax : Rs.%.2f\n", (annual - 1200000) * 0.06);
            
            System.out.print("\nDo you want to calculate another Income Tax (Y/N) : ");
            continueChoice = sc.next().toUpperCase().charAt(0);
        } while (continueChoice == 'Y');
    }

    public static void handleSSCLTax(Scanner sc) {
        char continueChoice;
        do {
            System.out.println("\n--- SSCL Tax Calculation ---");
            System.out.print("Enter total value : ");
            double val = sc.nextDouble();
            System.out.printf("SSCL Tax (2.5%) : Rs.%.2f\n", val * 0.025);
            
            System.out.print("\nDo you want to calculate another SSCL Tax (Y/N) : ");
            continueChoice = sc.next().toUpperCase().charAt(0);
        } while (continueChoice == 'Y');
    }

    public static void handleLeasingPayment(Scanner sc) {
        char continueChoice;
        do {
            System.out.println("\n+---------------------------------------+");
            System.out.println("|            LEASING PAYMENT            |");
            System.out.println("+---------------------------------------+");
            System.out.println("    [1] Calculate Monthly Installment\n    [2] Search Leasing Category\n    [3] Exit");
            System.out.print("\nEnter option -> ");
            int leaseSub = sc.nextInt();
            if (leaseSub == 3) return;

            if (leaseSub == 1) {
                System.out.print("Enter Amount : "); double p = sc.nextDouble();
                System.out.print("Annual Rate % : "); double rateInput = sc.nextDouble();
                double r = (rateInput / 100) / 12;
                System.out.print("Years : "); int n = sc.nextInt() * 12;
                double emi = (p * r * Math.pow(1 + r, n)) / (Math.pow(1 + r, n) - 1);
                System.out.printf("Monthly Installment : Rs.%.2f\n", emi);
            } else if (leaseSub == 2) {
                System.out.println("\nCategories: 1. Car  2. Van  3. SUV  4. Truck");
            }

            System.out.print("\nDo you want to calculate another Leasing Payment (Y/N) : ");
            continueChoice = sc.next().toUpperCase().charAt(0);
        } while (continueChoice == 'Y');
    }

    public static void pause(Scanner sc) {
        System.out.println("\nPress Enter to return to main menu...");
        sc.nextLine(); 
        sc.nextLine(); 
    }
}
