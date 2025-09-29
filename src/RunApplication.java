public class RunApplication {
    public static void main(String[] args) {
        java.util.Scanner scanner = new java.util.Scanner(System.in);


        System.out.print("Enter the cricketer name: ");
        String batsmanName = scanner.nextLine();

        System.out.print("Enter the stadium: ");
        String stadiumName = scanner.nextLine();

        System.out.print("Enter the total runs scored by " + batsmanName + " at " + stadiumName + ": ");
        int totalRuns = scanner.nextInt();

        CricketRunsScored cricketReport = new CricketRunsScored(batsmanName, stadiumName, totalRuns);


        System.out.println();
        cricketReport.printReport();

        scanner.close();
    }
}