import java.net.InetAddress;
import java.util.Scanner;

public class Analyzer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== DNS Query Performance Analyzer =====");
        System.out.print("Enter number of domains to test: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        String[] domains = new String[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Enter domain " + (i + 1) + ": ");
            domains[i] = sc.nextLine();
        }

        System.out.println("\nAnalyzing DNS query performance...\n");

        for (String domain : domains) {
            try {
                long startTime = System.currentTimeMillis();

                InetAddress address = InetAddress.getByName(domain);
                long endTime = System.currentTimeMillis();

                long responseTime = endTime - startTime;

                System.out.println("Domain: " + domain);
                System.out.println("Resolved IP: " + address.getHostAddress());
                System.out.println("Response Time: " + responseTime + " ms\n");
            } catch (Exception e) {
                System.out.println("Domain: " + domain);
                System.out.println("Error: Unable to resolve this domain.\n");
            }
        }

        System.out.println("===== Analysis Completed =====");
        sc.close();
    }
}
