import java.util.Scanner;

public class StudentEmailOperations {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter the student's email address: ");
        String rawEmail = sc.nextLine();
        String email = rawEmail.trim();
        System.out.println("\n9. Trimmed Email: '" + email + "'");
        int atIndex = email.indexOf('@');
        if (atIndex == -1) {
            System.out.println("Invalid email format: Missing '@' symbol.");
            scanner.close();
            return;
        }
        System.out.println("1. Length of email address: " + email.length());
        String username = email.substring(0, atIndex);
        System.out.println("2. Username: " + username);
        String domain = email.substring(atIndex + 1);
        System.out.println("3. Domain name: " + domain);
        if (domain.equalsIgnoreCase("bmsce.ac.in")) {
            System.out.println("   -> Verification: Valid BMSCE institutional email.");
        } else {
            System.out.println("   -> Verification: Does NOT belong to bmsce.ac.in.");
        }
        String lowerEmail = email.toLowerCase();
        System.out.println("4. Lowercase email: " + lowerEmail);
        System.out.print("\nEnter a prefix to check: ");
        String prefix = scanner.nextLine();
        if (email.startsWith(prefix)) {
            System.out.println("5. Yes, the email starts with '" + prefix + "'.");
        } else {
            System.out.println("5. No, the email does not start with '" + prefix + "'.");
        }
        boolean endsWithValidDomain = lowerEmail.endsWith("bmsce.ac.in");
        System.out.println("6. Ends with 'bmsce.ac.in': " + endsWithValidDomain);
        String updatedEmail = lowerEmail.replace("bmsce.ac.in", "cse.bmsce.ac.in");
        System.out.println("7. Updated email with department domain: " + updatedEmail);
        System.out.print("\nEnter a character or sequence to search : ");
        String sequence = scanner.nextLine();
        System.out.println("8. Contains '" + sequence + "': " + email.contains(sequence));
        System.out.print("\nEnter a second email address to compare: ");
        String secondEmail = scanner.nextLine().trim();
        if (email.equalsIgnoreCase(secondEmail)) {
            System.out.println("10. Result: Both email addresses are identical (ignoring case).");
        } else {
            System.out.println("10. Result: The email addresses are different.");
        }
        sc.close();
    }
}
