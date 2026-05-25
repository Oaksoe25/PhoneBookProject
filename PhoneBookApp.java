import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class PhoneBookApp {

    // File name
    static final String FILE_NAME = "phone.txt";

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            // Display menu
            System.out.println("\n===== PHONE BOOK MENU =====");
            System.out.println("1. Add Contact");
            System.out.println("2. View Contacts");
            System.out.println("3. Search Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine(); // clear buffer

            switch (choice) {
                case 1:
                    addContact();
                    break;

                case 2:
                    viewContacts();
                    break;

                case 3:
                    searchContact();
                    break;

                case 4:
                    deleteContact();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 5);
    }

    // ================= ADD CONTACT =================
    public static void addContact() {

        try {
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();

            System.out.print("Enter Phone Number: ");
            String phone = scanner.nextLine();

            // Check duplicate phone number
            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));
            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(" - ");

                if (data.length == 2 && data[1].equals(phone)) {
                    System.out.println("Phone number already exists!");
                    br.close();
                    return;
                }
            }

            br.close();

            // Write contact into file
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true));

            bw.write(name + " - " + phone);
            bw.newLine();

            bw.close();

            System.out.println("Contact added successfully!");

        } catch (FileNotFoundException e) {

            // Create file if not found
            try {
                File file = new File(FILE_NAME);
                file.createNewFile();

                addContact();

            } catch (IOException ex) {
                System.out.println("Error creating file.");
            }

        } catch (IOException e) {
            System.out.println("Error writing file.");
        }
    }

    // ================= VIEW CONTACTS =================
    public static void viewContacts() {

        try {

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;

            System.out.println("\n===== CONTACT LIST =====");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("No contacts found.");

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // ================= SEARCH CONTACT =================
    public static void searchContact() {

        try {

            System.out.print("Enter name or phone number to search: ");
            String keyword = scanner.nextLine().toLowerCase();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            String line;
            boolean found = false;

            System.out.println("\n===== SEARCH RESULT =====");

            while ((line = br.readLine()) != null) {

                if (line.toLowerCase().contains(keyword)) {
                    System.out.println(line);
                    found = true;
                }
            }

            br.close();

            if (!found) {
                System.out.println("No matching contact found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");

        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // ================= DELETE CONTACT =================
    public static void deleteContact() {

        try {

            System.out.print("Enter name or phone number to delete: ");
            String keyword = scanner.nextLine().toLowerCase();

            BufferedReader br = new BufferedReader(new FileReader(FILE_NAME));

            ArrayList<String> contacts = new ArrayList<>();

            String line;
            boolean deleted = false;

            while ((line = br.readLine()) != null) {

                if (line.toLowerCase().contains(keyword)) {
                    deleted = true;
                    continue;
                }

                contacts.add(line);
            }

            br.close();

            // Rewrite file
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME));

            for (String contact : contacts) {
                bw.write(contact);
                bw.newLine();
            }

            bw.close();

            if (deleted) {
                System.out.println("Contact deleted successfully!");
            } else {
                System.out.println("Contact not found.");
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found.");

        } catch (IOException e) {
            System.out.println("Error updating file.");
        }
    }
}