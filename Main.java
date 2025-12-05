//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.io.*;
import java.util.*;
import java.text.Normalizer;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
public static Scanner scanner = new Scanner(System.in);
public class Main {
    public void main(String[] args) {

    }
}

class BankSystem {
    private AccountManager accountManager = new AccountManager();
    private UserManager userManager = new UserManager();
    private int currentUserPermissions = 0;

    public void start() {
        boolean running = true;
        while (running) {
            int loginResult = login();
            if (loginResult == 1) { // Success
                mainMenu();
            } else if (loginResult == -1) { // Exit
                running = false;

            }
            // 0 means failed login, loop continues
        }
        System.out.println("Press any key to close the application");
        String g = scanner.nextLine();
        System.out.println("Application Closed Successfully..");

    }

    private int login() {
        System.out.println("\n_______________________________________________                             =====================                          ________________________________________________");
        System.out.println("=-- - - ------------ - - - - - -- - - - - - ------------ - - - - - - - - --=                       =-- - - - - - - - - ------------ - - - - - ------------- - - - - - -- - - --=");
        System.out.println("-----------------------------------------------------------------------------     LOGIN SCREEN    ------------------------------------------------------------------------------");
        System.out.println("=-- - - ------------ - - - - - -- - - - - - ------------ - - - - - - - - --=                       =-- - - - - - - - - ------------ - - - - ---------- --- - - - - - -- - - - --=\n");

        LocalDateTime now = LocalDateTime.now();
        System.out.println(now.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm a")));
        System.out.println("\"Write [\"CLOSE\"] to close the application\" \n\n");

        Boolean check = true;
        Boolean back = false;

        do {
            back = true;
            String username = InputValidator.validation("\nEnter the USERNAME : ", 25, 3);
            if (username.equalsIgnoreCase("CLOSE")) return -1;

            List<User> users = userManager.getAllUsers();
            for (User user : users) {
                if (user.getUsername().equalsIgnoreCase(username)) {
                    System.out.println("\n" + username.toUpperCase() + " @BANK_PROJECT.COM\n");
                    int tries = 3;
                    do {
                        check = false;
                        while (tries > 0) {
                            String password = InputValidator.validation("\nEnter the PASSWORD : ", 50, 4);
                            if (user.getPassword().equals(password))
                            {
                                currentUserPermissions = user.getPermissions();
                                return 1;
                            }
                            tries--;
                            System.out.println("\nThe PASSWORD is incorrect..!\n\n");
                            if (tries == 0) {
                                System.out.println("\nSorry..You entered a wrong PASSWORD three times..!");
                                return -1;
                            }
                            else if (InputValidator.validation("Do you want to try again ? ..(you have " + tries + " tries left..)\n", 3,2).equalsIgnoreCase("yes")) {
                                check = true;
                            }
                            else
                            {
                                check = false;
                                tries = 0;

                                if(InputValidator.validation("\nDo you want to try another username?..", 3,2).equalsIgnoreCase("yes"))
                                {
                                    back = false;
                                }
                                else
                                {
                                    return -1;
                                }
                            }
                        }
                    }while(check);
                }

            }

            if(back)
            {
                if (InputValidator.validation("\nThis username does not exist..do you want to try another username?..", 3,2).equalsIgnoreCase("yes")) {
                    back = false;
                }
                else
                {
                    back = true;
                }
            }


        }while(!back);


        return -1;
    }

    private void mainMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n============================================================================================================================================================================");

            System.out.println("=---------------------\"- - - - - - - -                                                                                               -- - - - - - - - ----------------------=");
            System.out.println("_____________________============================__________________ _ _ _ '| WELCOME TO APPLICATION |' _ _ _ __________________============================_____________________\n");
            System.out.println(" ================================================================================== MAIN  MENU ================================================================================ \n");
            System.out.println(".--------------------                                                                                                                                      --------------------.\n\n");
            System.out.println(" [1]  SHOW ALL ACCOUNTS \n");
            System.out.println(" [2]  SEARCH FOR ACCOUNT \n");
            System.out.println(" [3]  ADD ACCOUNT \n");
            System.out.println(" [4]  EDIT ACCOUNT \n");
            System.out.println(" [5]  DELETE ACCOUNT \n");
            System.out.println(" [6]  TRANSACTIONS \n");
            System.out.println(" [7]  MANAGE USERS \n");
            System.out.println(" [8]  LOGOUT \n");
            System.out.println("\n");

            String choiceStr = InputValidator.validationInteger3Times("Please select a choice from MAIN MENU : ", 1, 1);
            int choice = Integer.parseInt(choiceStr);


            switch (choice) {
                case 1:
                    if ((currentUserPermissions & 1) != 0) accountManager.printAllAccounts(accountManager.getAllAccounts());
                    else
                    {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}

                    System.out.println("Press any key to back to MAIN MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 2:
                    if ((currentUserPermissions & 2) != 0) accountManager.searchForAccount();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    System.out.println("Press any key to back to MAIN MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 3:
                    if ((currentUserPermissions & 4) != 0) accountManager.addAccount();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    System.out.println("Press any key to back to MAIN MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 4:
                    if ((currentUserPermissions & 8) != 0) accountManager.editAccount();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    System.out.println("Press any key to back to MAIN MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 5:
                    if ((currentUserPermissions & 16) != 0) accountManager.deleteAccount();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    System.out.println("Press any key to back to MAIN MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 6:
                    if ((currentUserPermissions & 32) != 0) transactionMenu();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    break;
                case 7:
                    if ((currentUserPermissions & 64) != 0) manageUsersMenu();
                    else {System.out.println("\n\nAccess denied !!..You do not have permission to do this..");}
                    break;
                case 8:
                    if (InputValidator.validation("\n\nAre you sure you want to log out?..", 3,2).equalsIgnoreCase("yes")) {
                        back = true;
                    }
                    break;

                default:
                    throw new IllegalStateException("Unexpected value: " + choice);
            }

        }
    }

    private void transactionMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-----------------------------------------------------------------------------     ============    ------------------------------------------------------------------------------");
            System.out.println("---------------------------------------------------------------------------     TRANSACTION MENU    ----------------------------------------------------------------------------");
            System.out.println("\n-----------------------------------------------------------------------------     ============    ------------------------------------------------------------------------------");
            System.out.println("\n");
            System.out.println(" [1]  DEPOSIT \n");
            System.out.println(" [2]  WITHDRAW \n");
            System.out.println(" [3]  TOTAL BALANCES \n");
            System.out.println(" [4]  MAIN MENU \n");
            System.out.println("\n");

            String choiceStr = InputValidator.validationInteger3Times("Please select a choice from TRANSACTION MENU : ", 1, 1);
            if(choiceStr != "")
            {
                int choice = Integer.parseInt(choiceStr);

                switch (choice) {
                    case 1:
                        accountManager.deposit();
                        System.out.println("Press any key to back to TRANSACTION MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 2:
                        accountManager.withdraw();
                        System.out.println("Press any key to back to TRANSACTION MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 3:
                        accountManager.checkBalance();
                        System.out.println("Press any key to back to TRANSACTION MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 4:
                        if (InputValidator.validation("\nDo you want to go back to MAIN MENU ?..", 3,2).equalsIgnoreCase("yes")) {
                            back = true;
                            System.out.println("\nPress Enter to back to MAIN MENU..\n");
                            new Scanner(System.in).nextLine();
                        }
                        break;
                }

            }
            else if(choiceStr == "")
            {
                System.out.println("\nPress Enter to back to MAIN MENU..\n");
                new Scanner(System.in).nextLine();
                back = true;
            }

        }
    }

    private void manageUsersMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n===============================================================================================================================================================================");

            System.out.println("==============================________________________________________======== MANAGE USERS MENU ========___________________________________________==============================\n");
            System.out.println("-----------------------------------------------------------------------------     ============    ------------------------------------------------------------------------------\n");

            System.out.println(" [1]  SHOW ALL USERS \n");
            System.out.println(" [2]  SEARCH FOR USER \n");
            System.out.println(" [3]  ADD USER \n");
            System.out.println(" [4]  EDIT USER \n");
            System.out.println(" [5]  DELETE USER \n");
            System.out.println(" [6]  MANAGE USER PERMISSIONS \n");
            System.out.println(" [7]  MAIN MENU \n");
            System.out.println("\n");

            String choiceStr = InputValidator.validationInteger3Times("Please select a choice from MANAGE USERS MENU: ", 1, 1);


            if(choiceStr != "")
            {
                int choice = Integer.parseInt(choiceStr);
                switch (choice) {
                    case 1:
                        userManager.printAllUsers(userManager.getAllUsers());
                        System.out.println("Press any key to back to MANAGE USERS MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 2:
                        userManager.searchForUser();
                        System.out.println("Press any key to back to MANAGE USERS MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 3:
                        userManager.addUser();
                        System.out.println("Press any key to back to MANAGE USERS MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 4:
                        userManager.editUser();
                        System.out.println("Press any key to back to MANAGE USERS MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 5:
                        userManager.deleteUser();
                        System.out.println("Press any key to back to MANAGE USERS MENU");
                        new Scanner(System.in).nextLine();
                        break;
                    case 6:
                        managePermissionsMenu();

                        break;
                    case 7:
                        if (InputValidator.validation("\nDo you want to go back to MAIN MENU?..", 3,2).equalsIgnoreCase("yes")) {
                            back = true;
                            System.out.println("\nPress Enter to back to MAIN MENU..\n");
                            new Scanner(System.in).nextLine();
                        }
                        break;
                }
            }
            else if(choiceStr == "")
            {
                System.out.println("\nPress Enter to back to MAIN MENU..\n");
                new Scanner(System.in).nextLine();
                back = true;
            }
        }
    }

    private void managePermissionsMenu() {
        boolean back = false;
        while (!back) {
            System.out.println("\n-----------------------------------------------------------------------------     ============    ------------------------------------------------------------------------------");

            System.out.println("_______________________________________________       =============          MANAGE PERMISSIONS MENU         =============      ________________________________________________");

            System.out.println("_______________________________________________------------------------------=======================----------------------------________________________________________________\n");
            System.out.println(" [1]  SHOW ALL USERS PERMISSIONS \n");
            System.out.println(" [2]  CHECK USER PERMISSIONS\n");
            System.out.println(" [3]  GIVE PERMISSIONS \n");
            System.out.println(" [4]  REMOVE PERMISSIONS \n");
            System.out.println(" [5]  MANAGE USERS MENU \n");
            System.out.println("\n");

            String choiceStr = InputValidator.validationInteger3Times("Please select a choice from MANAGE PERMISSIONS MENU: ", 1, 1);
            int choice = Integer.parseInt(choiceStr);

            switch (choice) {
                case 1:
                    List<User> users = userManager.getAllUsers();
                    for(User u : users) userManager.printOneUserPermissions(u);
                    System.out.println("Press any key to back to MANAGE PERMISSIONS MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 2:
                    String username = InputValidator.validation("\nEnter the USERNAME : ", 25, 4);
                    List<User> users2 = userManager.getAllUsers();
                    boolean found = false;
                    for(User u : users2) {
                        if(u.getUsername().equalsIgnoreCase(username)) {
                            userManager.printOneUserPermissions(u);
                            found = true;
                        }
                    }
                    if(!found) System.out.println("User not found.");
                    System.out.println("Press any key to back to MANAGE PERMISSIONS MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 3:
                    // Give permissions logic
                    givePermissions();
                    System.out.println("Press any key to back to MANAGE PERMISSIONS MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 4:
                    // Remove permissions logic
                    removePermissions();
                    System.out.println("Press any key to back to MANAGE PERMISSIONS MENU");
                    new Scanner(System.in).nextLine();
                    break;
                case 5:
                    if (InputValidator.validation("\nDo you want to go back to MANAGE USER MENU?..", 3,2).equalsIgnoreCase("yes")) {
                        back = true;
                    }
                    System.out.println("Press any key to back to MANAGE USER MENU");
                    new Scanner(System.in).nextLine();
                    break;
            }
            if (!back) {
                System.out.println("\nPress Enter to back to MANAGE PERMISSIONS MENU..\n");
                new Scanner(System.in).nextLine();
            }
        }
    }

    private void givePermissions() {
        String username = InputValidator.validation("\nPlease write the USERNAME: ", 25, 4);
        List<User> users = userManager.getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                found = true;
                userManager.printOneUserPermissions(user);

                if (InputValidator.validation("\nDo you want to give PERMISSIONS ? ", 3,2).equalsIgnoreCase("yes")) {
                    int p = user.getPermissions();
                    if (InputValidator.validation("\nDo you want to give full access ? ", 3,2).equalsIgnoreCase("yes")) {
                        p = 127;
                    } else {
                        if (InputValidator.validation("\nDo you want to give access to:\nShowing accounts ? ", 3,2).equalsIgnoreCase("yes")) p |= 1;
                        if (InputValidator.validation("\nSearching for account ? ", 3,2).equalsIgnoreCase("yes")) p |= 2;
                        if (InputValidator.validation("\nAdding new account ? ", 3,2).equalsIgnoreCase("yes")) p |= 4;
                        if (InputValidator.validation("\nEditing account ? ", 3,2).equalsIgnoreCase("yes")) p |= 8;
                        if (InputValidator.validation("\nDeleting account ? ", 3,2).equalsIgnoreCase("yes")) p |= 16;
                        if (InputValidator.validation("\nTransactions interface ? ", 3,2).equalsIgnoreCase("yes")) p |= 32;
                        if (InputValidator.validation("\nManaging users ? ", 3,2).equalsIgnoreCase("yes")) p |= 64;
                    }
                    if (p != user.getPermissions()) {
                        if (InputValidator.validation("\n\nAre you sure you want to give these permissions for this user?..", 3,2).equalsIgnoreCase("yes")) {
                            user.setPermissions(p);
                            userManager.saveAllUsers(users);
                            System.out.println("\n\nDone..These user permissions have been GIVEN successfully..\n\n");
                        }
                    } else {
                        System.out.println("\nPermissions unchanged.");
                    }
                }
            }
        }
        if (!found) System.out.println("\n\nSorry.. This user does not exist\n\n");
    }

    private void removePermissions() {
        String username = InputValidator.validation("\nPlease write the USERNAME: ", 25, 4);
        List<User> users = userManager.getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                found = true;
                userManager.printOneUserPermissions(user);

                if (InputValidator.validation("\nDo you want to remove PERMISSIONS? ", 3,2).equalsIgnoreCase("yes")) {
                    int p = user.getPermissions();
                    if (InputValidator.validation("\nDo you want to remove all permissions ? ", 3,2).equalsIgnoreCase("yes")) {
                        p = 0;
                    } else {
                        if (InputValidator.validation("\nDo you want to remove permission from:\nShowing accounts ? ", 3,2).equalsIgnoreCase("yes")) p &= ~1;
                        if (InputValidator.validation("\nSearching for account ? ", 3,2).equalsIgnoreCase("yes")) p &= ~2;
                        if (InputValidator.validation("\nAdding account ? ", 3,2).equalsIgnoreCase("yes")) p &= ~4;
                        if (InputValidator.validation("\nEditing account ? ", 3,2).equalsIgnoreCase("yes")) p &= ~8;
                        if (InputValidator.validation("\nDeleting account ? ", 3,2).equalsIgnoreCase("yes")) p &= ~16;
                        if (InputValidator.validation("\nTransactions interface ? ", 3,2).equalsIgnoreCase("yes")) p &= ~32;
                        if (InputValidator.validation("\nManaging users ? ", 3,2).equalsIgnoreCase("yes")) p &= ~64;
                    }

                    if (p != user.getPermissions()) {
                        if (InputValidator.validation("\n\nAre you sure you want to remove these permissions from this user?..", 3,2).equalsIgnoreCase("yes")) {
                            user.setPermissions(p);
                            userManager.saveAllUsers(users);
                            System.out.println("\n\nDone..These user permissions have been REMOVED successfully..\n\n");
                        }
                    } else {
                        System.out.println("\nPermissions unchanged.");
                    }
                }
            }
        }
        if (!found) System.out.println("\n\nSorry.. This user does not exist\n\n");
    }
}

class AccountManager {
    private static final String ACCOUNTS_FILE = "C:\\Users\\abdal\\Downloads\\FILE.txt";
    private static final String DELIMITER = "//";

    public List<Account> getAllAccounts() {
        List<Account> accounts = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ACCOUNTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    Account acc = parseAccount(line);
                    if (acc != null) {
                        accounts.add(acc);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File could not be opened or created.");
        }
        return accounts;
    }

    public void saveAllAccounts(List<Account> accounts) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ACCOUNTS_FILE))) {
            for (Account acc : accounts) {
                if (!acc.isDeletion()) {
                    bw.write(convertAccountToString(acc));
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    public void appendAccount(Account acc) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ACCOUNTS_FILE, true))) {
            bw.write(convertAccountToString(acc));
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error appending to file.");
        }
    }

    private Account parseAccount(String line) {
        String cleanLine = line.replace("[[", "").replace("]]", "");
        List<String> tokens = new ArrayList<>();
        int end;
        String temp = cleanLine;
        while ((end = temp.indexOf(DELIMITER)) != -1) {
            tokens.add(temp.substring(0, end));
            temp = temp.substring(end + DELIMITER.length());
        }
        tokens.add(temp);

        if (tokens.size() >= 7) {
            return new Account(
                    tokens.get(0),
                    tokens.get(1),
                    tokens.get(2),
                    tokens.get(3),
                    tokens.get(4),
                    tokens.get(5),
                    Float.parseFloat(tokens.get(6))
            );
        }
        return null;
    }

    private String convertAccountToString(Account acc) {
        return "[[" + acc.getAccountNumber() + DELIMITER +
                acc.getPin() + DELIMITER +
                acc.getFullName() + DELIMITER +
                acc.getAge() + DELIMITER +
                acc.getFullAddress() + DELIMITER +
                acc.getPhone() + DELIMITER +
                acc.getBalance() + "]]";
    }

    public void printAccount(Account acc, boolean showSensitive) {
        System.out.println("\n");
        System.out.printf("%-25s: %s%n", "The FULLNAME", acc.getFullName().toUpperCase());
        System.out.printf("%-25s: %s%n", "The AGE", acc.getAge());
        System.out.printf("%-25s: %s%n", "The ADDRESS", acc.getFullAddress().toUpperCase());

        String phoneDisplay = showSensitive ? acc.getPhone() : hashString(acc.getPhone());
        System.out.printf("%-25s: %s%n", "The PHONE-NUMBER", phoneDisplay);

        String balanceDisplay = showSensitive ? String.valueOf(acc.getBalance()) : hashString(String.valueOf(acc.getBalance()));
        System.out.printf("%-25s: %s%n", "The BALANCE", balanceDisplay);

        System.out.printf("%-25s: %s%n", "The ACCOUNT-NUMBER", acc.getAccountNumber());

        String pinDisplay = showSensitive ? acc.getPin() : hashString(acc.getPin());
        System.out.printf("%-25s: %s%n", "The PIN", pinDisplay);

        System.out.println("\n");
    }

    private String hashString(String text) {
        return "*".repeat(text.length());
    }

    public void printAllAccounts(List<Account> accounts) {
        System.out.println("THE ACCOUNTS LIST (" + accounts.size() + ")_\n\n");
        for (Account acc : accounts) {
            printAccount(acc, false);
        }
    }

    public void searchForAccount() {
        String accNum = InputValidator.validation("Please enter the ACCOUNT NUMBER : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                printAccount(acc, false);
                if (InputValidator.validation("\nDo you want to view hashed data ? (yes/no) ", 3,2).equalsIgnoreCase("yes")) {
                    boolean viewing = false;
                    do {
                        String pin = InputValidator.validationInteger3Times("\n\nPlease enter the PIN : ", 6, 4);
                        if (pin.equals(acc.getPin())) {
                            printAccount(acc, true);
                            viewing = true;
                        } else {
                            if (!InputValidator.validation("Wrong PIN, do you want to try again ? ", 3,2).equalsIgnoreCase("yes")) {
                                viewing = true;
                            }
                        }
                    } while (!viewing);
                }
            }
        }
        if (!found) System.out.println("\nSorry.. This acount does not exist\n\n");
    }

    public void deleteAccount() {
        String accNum = InputValidator.validation("Please enter the ACCOUNT NUMBER : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                printAccount(acc, false);
                if (InputValidator.validation("\nAre you sure you want to delete this account ? .. ", 3,2).equalsIgnoreCase("yes")) {
                    acc.setDeletion(true);
                    saveAllAccounts(accounts);
                    System.out.println("\nDone..This account has been DELETED successfully..\n\n");
                }
            }
        }
        if (!found) System.out.println("\nSorry.. This account does not exist\n\n");
    }

    public void editAccount() {
        String accNum = InputValidator.validation("Please enter the ACCOUNT NUMBER : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                printAccount(acc, false);
                if (InputValidator.validation("\nDo you want to edit this account ? (yes/no)..", 3,2).equalsIgnoreCase("yes")) {
                    if (InputValidator.validation("\n\nDo you want to change the NAME ? ", 3,2).equalsIgnoreCase("yes")) {
                        acc.setFullName(readFullname());
                    }
                    if (InputValidator.validation("\nDo you want to change the AGE ? ", 3,2).equalsIgnoreCase("yes")) {
                        acc.setAge(readAge());
                    }
                    if (InputValidator.validation("\nDo you want to change the ADDRESS ? ", 3,2).equalsIgnoreCase("yes")) {
                        acc.setFullAddress(readAddress());
                    }
                    if (InputValidator.validation("\nDo you want to change the PHONE NUMBER ? ", 3,2).equalsIgnoreCase("yes")) {
                        acc.setPhone(readPhoneNumber());
                    }
                    if (InputValidator.validation("\nDo you want to change the PIN ? ", 3,2).equalsIgnoreCase("yes")) {
                        acc.setPin(readPIN());
                    }

                    if (InputValidator.validation("\nAre you sure you want to make these changes to this account ? (yes/no)..", 3,2).equalsIgnoreCase("yes")) {
                        saveAllAccounts(accounts);
                        System.out.println("\nDone..The details of this account have CHANGED successfully..\n\n");
                    }
                }
            }
        }
        if (!found) System.out.println("\nSorry.. This account does not exist\n\n");
    }

    public void addAccount() {
        List<Account> accounts = getAllAccounts();
        Account newAcc = new Account();

        Random rand = new Random();
        String newId;
        boolean unique;
        do {
            unique = true;
            newId = String.valueOf(1000000000L + (long)(rand.nextDouble() * 9000000000L));
            for (Account acc : accounts) {
                if (acc.getAccountNumber().equals(newId)) {
                    unique = false;
                    break;
                }
            }
        } while (!unique);
        newAcc.setAccountNumber(newId);

        newAcc.setFullName(readFullname());
        newAcc.setAge(readAge());
        newAcc.setFullAddress(readAddress());
        newAcc.setPhone(readPhoneNumber());
        newAcc.setBalance(0);
        newAcc.setPin(readPIN());

        if (InputValidator.validation("\nAre you sure you want to add this account ?(yes/no).. ", 3,2).equalsIgnoreCase("yes")) {
            appendAccount(newAcc);
            System.out.println("\nDone..The account has been ADDED successfully..\n\n");
        }
    }

    private String readFullname() {
        String first = InputValidator.validationString3Times("\nEnter the FIRSTNAME : ", 20, 4);
        String middle = InputValidator.validationString3Times("\nEnter the MIDDLENAME : ", 20, 4);
        String last = InputValidator.validationString3Times("\nEnter the LASTNAME : ", 20, 4);
        return  first +'-'+ middle +'-'+ last;
    }

    private String readAge() {
        String age = InputValidator.validationInteger3Times("Enter the AGE : ", 2, 1);
        return age;
    }

    private String readAddress() {
        String country = InputValidator.validationString3Times("\nEnter the COUNTRY : ", 20,3);
        String city = InputValidator.validationString3Times("\nEnter the CITY : ", 20,3);
        String town = InputValidator.validationString3Times("\nEnter the TOWN : ", 20,3);
        String street = InputValidator.validation("\nEnter the STREET : ", 20, 1);
        String house = InputValidator.validation("\nEnter the HOUSE NUMBER : ", 20, 1);
        return country + "-" + city + "-" + town + "-" + street + "-" + house;
    }

    private String readPhoneNumber() {
        String phone = InputValidator.validationInteger3Times("\nEnter the PHONE NUMBER (9-11 Digits): \n", 11, 9);
        return phone;
    }

    private String readPIN() {
        String pin, rePin;
        do {
            pin = InputValidator.validationInteger3Times("\nEnter the PIN (4 - 6) : \n", 6, 4);
            System.out.println("\nRe-enter the PIN : \n");
            Scanner sc = new Scanner(System.in);
            rePin = sc.nextLine().trim();
            if (!rePin.equals(pin)) {
                System.out.println("\nThe PINs do not match!.. \n");
                if (!InputValidator.validation("\nDo you want to try again ? ..", 3,2).equalsIgnoreCase("yes")) {
                    return "";
                }
            } else {
                break;
            }
        } while (true);
        return pin;
    }

    public void deposit() {
        String accNum = InputValidator.validationInteger3Times("\nPlease enter the ACCOUNT NUMBER for deposit : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                boolean authenticated = false;
                do {
                    String pin = InputValidator.validationInteger3Times("\n\nPlease enter the PIN : ", 6, 4);
                    if (pin.equals(acc.getPin())) {
                        authenticated = true;
                        printAccount(acc, true);
                        boolean validAmount = false;
                        do {
                            float amount = Float.parseFloat(InputValidator.validationInteger3Times("\n\nPlease enter the amount you want to deposit : ", 15, 1));
                            if (amount <= 100000) {
                                if (InputValidator.validation("\n\n\"Confirmation\": Are you sure you want to complete this process ? .. ", 3,2).equalsIgnoreCase("yes")) {
                                    acc.setBalance(acc.getBalance() + amount);
                                    saveAllAccounts(accounts);
                                    System.out.println("\n\nThe amount has been deposited into your account successfully..\n\n");
                                    System.out.println("Your BALANCE is : " + acc.getBalance());
                                    validAmount = true;
                                } else {
                                    validAmount = true;
                                }
                            } else {
                                System.out.println("\n\nSorry.. The entered amount exceeds the allowed limit..! (100,000-USD) maximum");
                            }
                        } while (!validAmount);
                    } else {
                        if (!InputValidator.validation("Wrong PIN, do you want to try again ? ", 3,2).equalsIgnoreCase("yes")) {
                            authenticated = true;
                        }
                    }
                } while (!authenticated);
            }
        }
        if (!found) System.out.println("\nSorry.. This account does not exist\n\n");
    }

    public void withdraw() {
        String accNum = InputValidator.validationInteger3Times("\nPlease enter the ACCOUNT NUMBER for withdraw : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;

        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                boolean authenticated = false;
                do {
                    String pin = InputValidator.validationInteger3Times("\n\nPlease enter the PIN : ", 6, 4);
                    if (pin.equals(acc.getPin())) {
                        authenticated = true;
                        printAccount(acc, true);
                        boolean validAmount = false;
                        do {
                            float amount = Float.parseFloat(InputValidator.validationInteger3Times("\n\nPlease enter the amount you want to withdraw : ", 15, 1));
                            if (amount <= acc.getBalance()) {
                                if (InputValidator.validation("\n\n\"Confirmation\": Are you sure you want to complete this process ? .. ", 3,2).equalsIgnoreCase("yes")) {
                                    acc.setBalance(acc.getBalance() - amount);
                                    saveAllAccounts(accounts);
                                    System.out.println("\n\nThe amount has been withdrawed from your account successfully..\n\n");
                                    System.out.println("Your BALANCE is : " + acc.getBalance());
                                    validAmount = true;
                                } else {
                                    validAmount = true;
                                }
                            } else {
                                System.out.println("\n\nSorry.. The entered amount exceeds the allowed limit..! ");
                            }
                        } while (!validAmount);
                    } else {
                        if (!InputValidator.validation("Wrong PIN, do you want to try again ? ", 3,2).equalsIgnoreCase("yes")) {
                            authenticated = true;
                        }
                    }
                } while (!authenticated);
            }
        }
        if (!found) System.out.println("\nSorry.. This account does not exist\n\n");
    }

    public void checkBalance() {
        String accNum = InputValidator.validationInteger3Times("\nPlease enter the ACCOUNT NUMBER : ", 15, 8);
        List<Account> accounts = getAllAccounts();
        boolean found = false;
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNum)) {
                found = true;
                boolean authenticated = false;
                do {
                    String pin = InputValidator.validationInteger3Times("\n\nPlease enter the PIN : ", 6, 4);
                    if (pin.equals(acc.getPin())) {
                        authenticated = true;
                        printAccount(acc, true);
                    } else {
                        if (!InputValidator.validation("Wrong PIN, do you want to try again ? ", 3,2).equalsIgnoreCase("yes")) {
                            authenticated = true;
                        }
                    }
                } while (!authenticated);
            }
        }
        if (!found) System.out.println("\nSorry.. This account does not exist\n\n");
    }
}

class UserManager {
    private static final String USERS_FILE = "C:\\Users\\abdal\\source\\repos\\ConsoleApplication13\\USERS.txt";
    private static final String DELIMITER = "|";

    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    User user = parseUser(line);
                    if (user != null) {
                        users.add(user);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("File could not be opened or created.");
        }
        return users;
    }

    public void saveAllUsers(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE))) {
            for (User user : users) {
                if (!user.isDeletion()) {
                    bw.write(convertUserToString(user));
                    bw.newLine();
                }
            }
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }
    }

    public void appendUser(User user) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(USERS_FILE, true))) {
            bw.write(convertUserToString(user));
            bw.newLine();
        } catch (IOException e) {
            System.out.println("Error appending to file.");
        }
    }

    private User parseUser(String line) {
        String cleanLine = line.replace("{", "").replace("}", "");
        String[] parts = cleanLine.split("\\" + DELIMITER);

        if (parts.length >= 3) {
            return new User(
                    parts[0],
                    parts[1],
                    Integer.parseInt(parts[2])
            );
        }
        return null;
    }

    private String convertUserToString(User user) {
        return "{" + user.getUsername() + DELIMITER +
                user.getPassword() + DELIMITER +
                user.getPermissions() + "}";
    }

    public void printUser(User user, boolean showSensitive, boolean showPermissions) {
        System.out.printf("%-25s: %s%n", "The USERNAME", user.getUsername().toUpperCase());

        String passwordDisplay = showSensitive ? user.getPassword() : "*".repeat(user.getPassword().length());
        System.out.printf("%-25s: %s%n", "The PASSWORD", passwordDisplay);

        String permDisplay = showPermissions ? String.valueOf(user.getPermissions()) : "*";
        System.out.printf("%-25s: %s%n", "The PERMISSIONS", permDisplay);
    }

    public void printAllUsers(List<User> users) {
        System.out.println("THE USERS LIST (" + users.size() + ")_\n\n\n");
        for (User user : users) {
            printUser(user, false, false);
            System.out.println();
        }
    }

    public void searchForUser() {
        String username = InputValidator.validation("\nEnter the USERNAME : ", 25, 4);
        List<User> users = getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                found = true;
                printUser(user, false, false);
                if (InputValidator.validation("\nDo you want to view hashed data ? (yes/no) ", 3,2).equalsIgnoreCase("yes")) {
                    boolean viewing = false;
                    do {
                        String pass = InputValidator.validation("\n\nPlease enter the PASSWORD : ", 100, 1);
                        if (pass.equals(user.getPassword())) {
                            printUser(user, true, true);
                            viewing = true;
                        } else {
                            if (!InputValidator.validation("Wrong PASSWORD, do you want to try again ? ", 3,2).equalsIgnoreCase("yes")) {
                                viewing = true;
                            }
                        }
                    } while (!viewing);
                }
            }
        }
        if (!found) System.out.println("\nSorry.. This user does not exist\n\n");
    }

    public void addUser() {
        List<User> users = getAllUsers();
        String username;
        boolean exists;
        do {
            exists = false;
            username = InputValidator.validation("\nEnter the USERNAME : ", 25, 4);
            for (User u : users) {
                if (u.getUsername().equals(username)) {
                    exists = true;
                    System.out.println("\n\nThis USER is already exist..\n");
                    if (!InputValidator.validation("Do you want to try again ?..", 3,2).equalsIgnoreCase("yes")) {
                        return;
                    }
                }
            }
        } while (exists);

        String password = readNewPassword();
        if (!password.isEmpty()) {
            User newUser = new User(username, password, 0);
            newUser = addingPermissionToNewUser(newUser);

            if (InputValidator.validation("\nAre you sure you want to add this user ? (yes/no).. ", 3,2).equalsIgnoreCase("yes")) {
                appendUser(newUser);
                System.out.println("\nDone..The user has been ADDED successfully..\n\n");
            }
        }
    }

    public void editUser() {
        String username = InputValidator.validation("\nEnter the USERNAME : ", 25, 4);
        List<User> users = getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                found = true;
                printUser(user, false, false);
                if (InputValidator.validation("\nDo you want to edit this user?..", 3,2).equalsIgnoreCase("yes")) {
                    if (InputValidator.validation("\n\nDo you want to change the USERNAME? ", 3,2).equalsIgnoreCase("yes")) {
                        String newName;
                        boolean nameExists;
                        do {
                            nameExists = false;
                            newName = InputValidator.validation("\n\nPlease write the new USERNAME: ", 25, 4);
                            if (newName.equals(user.getUsername())) {
                                System.out.println("\n\nThis username matches the existing username ..!");
                                nameExists = true;
                            }
                            if (!nameExists) user.setUsername(newName);
                        } while (nameExists && InputValidator.validation("\nDo you want to try again?..", 3,2).equalsIgnoreCase("yes"));
                    }

                    if (InputValidator.validation("\n\nDo you want to change the PASSWORD? ", 3,2).equalsIgnoreCase("yes")) {
                        String newPass, rePass;
                        boolean passLoop;
                        do {
                            passLoop = false;
                            newPass = InputValidator.validation("\n\nPlease write the new PASSWORD: ", 50, 4);
                            rePass = InputValidator.validation("\n\nRewrite the new PASSWORD: ", 50, 4);
                            if (newPass.equals(rePass)) {
                                if (newPass.equals(user.getPassword())) {
                                    System.out.println("\n\nThis password matches the existing password ..!");
                                    passLoop = true;
                                } else {
                                    user.setPassword(newPass);
                                }
                            } else {
                                System.out.println("\n\nPasswords do not match!..");
                                passLoop = true;
                            }
                        } while (passLoop && InputValidator.validation("do you want to try again?.. ", 3,2).equalsIgnoreCase("yes"));
                    }

                    if (InputValidator.validation("\nAre you sure you want to make these changes to this user..", 3,2).equalsIgnoreCase("yes")) {
                        saveAllUsers(users);
                        System.out.println("\nDone..The details of this user have been CHANGED successfully..\n\n");
                    }
                }
            }
        }
        if (!found) System.out.println("\nSorry ..This user does not exist");
    }

    public void deleteUser() {
        String username = InputValidator.validation("\nEnter the USERNAME : ", 25, 4);
        List<User> users = getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                found = true;
                printUser(user, false, false);
                if (InputValidator.validation("\nDo you want to delete this user?..", 3,2).equalsIgnoreCase("yes")) {
                    if (InputValidator.validation("\nAre you sure you want to delete this user..", 3,2).equalsIgnoreCase("yes")) {
                        user.setDeletion(true);
                        saveAllUsers(users);
                        System.out.println("\nDone..This user has been DELETED successfully..\n\n");
                    }
                }
            }
        }
        if (!found) System.out.println("\nSorry.. This user does not exist\n\n");
    }

    private User addingPermissionToNewUser(User user) {
        if (InputValidator.validation("\nDo you want to give PERMISSIONS ? ", 3,2).equalsIgnoreCase("yes")) {
            if (InputValidator.validation("\nDo you want to give full access ? ", 3,2).equalsIgnoreCase("yes")) {
                user.setPermissions(127);
            } else {
                int perm = 0;
                if (InputValidator.validation("\nDo you want to give access to:\nShowing accounts ? ", 3,2).equalsIgnoreCase("yes")) perm |= 1;
                if (InputValidator.validation("\nSearching for account ? ", 3,2).equalsIgnoreCase("yes")) perm |= 2;
                if (InputValidator.validation("\nAdding new account ? ", 3,2).equalsIgnoreCase("yes")) perm |= 4;
                if (InputValidator.validation("\nEditing account ? ", 3,2).equalsIgnoreCase("yes")) perm |= 8;
                if (InputValidator.validation("\nDeleting account ? ", 3,2).equalsIgnoreCase("yes")) perm |= 16;
                if (InputValidator.validation("\nTransactions interface ? ", 3,2).equalsIgnoreCase("yes")) perm |= 32;
                if (InputValidator.validation("\nManaging users ? ", 3,2).equalsIgnoreCase("yes")) perm |= 64;
                user.setPermissions(perm);
            }
        }
        return user;
    }

    private String readNewPassword() {
        String pass = InputValidator.validation("\nEnter the PASSWORD : ", 50, 4);
        String rePass = InputValidator.validation("\nRe-enter the PASSWORD : ", 50, 4);
        if (!pass.equals(rePass)) {
            System.out.println("\nThe passwords do not match..");
            return "";
        }
        return pass;
    }

    public void printOneUserPermissions(User user) {
        System.out.printf("%-25s: %s%n%n", "USERNAME", user.getUsername().toUpperCase());
        System.out.printf("%-25s/ %s%n", "SHOW ALL ACCOUNTS", (user.getPermissions() & 1) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "SEARCH FOR ACCOUNT", (user.getPermissions() & 2) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "ADD ACCOUNT", (user.getPermissions() & 4) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "EDIT ACCOUNT", (user.getPermissions() & 8) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "DELETE ACCOUNT", (user.getPermissions() & 16) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "TRANSACTIONS", (user.getPermissions() & 32) != 0 ? "YES" : "NO");
        System.out.printf("%-25s/ %s%n", "MANAGE USERS", (user.getPermissions() & 64) != 0 ? "YES" : "NO");
        System.out.println("-------------------------------------------------\n");
    }

    public void managePermissions() {
    }

    public void givePermissions() {
        String username = InputValidator.validation("\nPlease write the USERNAME: ", 25, 4);
        List<User> users = getAllUsers();
        boolean found = false;
        for (User user : users) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                found = true;
                printOneUserPermissions(user);

                // Simplified for brevity in this method call
                System.out.println("Permission giving logic placeholder.");
            }
        }
        if (!found) System.out.println("\n\nSorry.. This user does not exist\n\n");
    }
}

class InputValidator
{

    public static String writingQuestion(String q) {
        System.out.println("\n" + q);
        return scanner.nextLine().strip();
    }

    public static boolean isItEmpty(String text) {
        if (text == null || text.trim().isEmpty()) {
            System.out.println("\nInvalid entry! you have enterd empty data..\n");
            return true;
        }
        return false;
    }

    public static boolean isItLettersAll(String text)
    {
        if (!text.matches("[a-zA-Z]+"))
        {
            System.err.println("\nInvalid entry! please enter LETTERS only..\n");
            return false;
        }
        return true;
    }

    public static boolean isItNumbersAll(String text)
    {
        if (!text.matches("-?\\d+"))
        {
            System.out.println("\nInvalid entry! please enter NUMBERS only..\n");
            return false;
        }
        return true;
    }

    public static boolean checkStringLengthIsRight(String text, int maxLength, int minLength) {
        if (text == null) {
            System.out.println("\nSorry, The text you entered is empty.. \n");
            return false;
        }

        // 1) Normalize unicode (توحيد التشكيل)
        text = Normalizer.normalize(text, Normalizer.Form.NFC);

        // 2) Remove control / invisible characters (مثل BOM, zero-width)
        text = text.replaceAll("\\p{C}", ""); // \p{C} = Other (control + invisible)

        // 3) Trim leading/trailing whitespace and collapse repeated whitespace to single space
        text = text.trim().replaceAll("\\s+", " ");

        // --- if you want to ignore punctuation (commas, dots) in length check, uncomment:
        // text = text.replaceAll("\\p{Punct}", ""); // يحذف علامات الترقيم

        int len = text.length();

        // debug اختياري:
        // System.out.println("DEBUG: cleaned='" + text + "' length=" + len);

        if (len > maxLength) {
            System.out.println("\nSorry, The text you entered is too long.. (length: " + len + ", max: " + maxLength + ")\n");
            return false;
        }
        if (len < minLength) {
            System.out.println("\nSorry, The text you entered is too short.. (length: " + len + ", min: " + minLength + ")\n");
            return false;
        }
        return true;
    }

    public static String validationString3Times(String question, int length, int shortness) {
        final int MAX_ATTEMPTS = 3;
        String text = "";
        String answer;

        while (true) { // الحلقة الرئيسية: نعود إليها فقط لو المستخدم أراد "try again"
            int attempts = 0;
            boolean valid = false;

            while (attempts < MAX_ATTEMPTS && !valid) {
                text = writingQuestion(question);

                // تحقق من الصحة
                boolean wrong = isItEmpty(text) || !isItLettersAll(text) || !checkStringLengthIsRight(text, length, shortness);

                if (!wrong) {
                    valid = true;
                    break; // نجح، نخرج الزمـان ونُعيد text
                } else {
                    attempts++;
                    int remaining = MAX_ATTEMPTS - attempts;
                    System.out.println("\nInvalid input. " + (remaining > 0 ? ("You have " + remaining + " attempt(s) left.") : "No attempts left."));
                }
            }

            if (valid) {
                return text; // إدخال صالح — نرجع مباشرة
            }

            // لم يحدث إدخال صالح خلال المحاولات الثلاث — اسأل المستخدم إذا يريد المحاولة من جديد
            do {
                answer = writingQuestion("\nDo you want to try again? (yes/no): ");
            } while (!"yes".equalsIgnoreCase(answer) && !"no".equalsIgnoreCase(answer));

            if ("yes".equalsIgnoreCase(answer)) {
                // سيبدأ while(true) دورة جديدة (attempts يُعاد تهيئته تلقائيا)
                continue;
            } else {
                // لا يريد المحاولة مجدداً — أعد نص فارغ (أو تستطيع إرجاع null بحسب تصميمك)
                return "";
            }
        }
    }

    public static String validationInteger3Times(String question, int length, int shortness) {
        final int MAX_ATTEMPTS = 3;
        String text = "";
        String answer;

        while (true) { // الحلقة الرئيسية: نعود إليها فقط لو المستخدم أراد "try again"
            int attempts = 0;
            boolean valid = false;

            while (attempts < MAX_ATTEMPTS && !valid) {
                text = writingQuestion(question);

                // تحقق من الصحة
                boolean wrong = isItEmpty(text) || !isItNumbersAll(text) || !checkStringLengthIsRight(text, length, shortness);

                if (!wrong) {
                    valid = true;
                    break; // نجح، نخرج الزمـان ونُعيد text
                } else {
                    attempts++;
                    int remaining = MAX_ATTEMPTS - attempts;
                    System.out.println("\nInvalid input. " + (remaining > 0 ? ("You have " + remaining + " attempt(s) left.") : "No attempts left."));
                }
            }

            if (valid) {
                return text; // إدخال صالح — نرجع مباشرة
            }

            // لم يحدث إدخال صالح خلال المحاولات الثلاث — اسأل المستخدم إذا يريد المحاولة من جديد
            do {
                answer = writingQuestion("\nDo you want to try again? (yes/no): ");
            } while (!"yes".equalsIgnoreCase(answer) && !"no".equalsIgnoreCase(answer));

            if ("yes".equalsIgnoreCase(answer)) {
                // سيبدأ while(true) دورة جديدة (attempts يُعاد تهيئته تلقائيا)
                continue;
            } else {
                // لا يريد المحاولة مجدداً — أعد نص فارغ (أو تستطيع إرجاع null بحسب تصميمك)
                return "";
            }
        }
    }

    public static String validation(String question, final int length, final int shortness) {
        String text;
        do {
            text = writingQuestion(question);
        } while (text.isEmpty() || !checkStringLengthIsRight(text, length, shortness));

        return text;
    }

    public static String isPasswordWeak(String password) {

        if(password.isEmpty() || password == null)
        {
            return "UNKNOWN";
        }

        int strength = 0;

        int lower = 1;
        int upper = 2;
        int number = 4;
        int goodLengh = 8;
        int symbol = 16;
        int greatLength = 32;

        if (password.length() < 6) { return "VERY WEAK!";}
        if (password.length() > 7) strength =  (strength | goodLengh);
        if (password.length() > 12)  strength =  (strength | greatLength);
        if(password.matches(".*[^\\p{L}\\p{N}].*"))
        {
            strength =  (strength | symbol);
        }

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) strength =  (strength | number);
            if (Character.isLowerCase(c)) strength =  (strength | lower);
            if (Character.isUpperCase(c)) strength =  (strength | upper);
        }



        // TIER SYSTEM (bitwise decision making)
        boolean hasLetters = (strength & (lower | upper)) != 0;
        boolean hasBothCases = (strength & (lower | upper)) == (lower | upper);
        boolean hasNumber = (strength & number) != 0;
        boolean hasSymbol = (strength & symbol) != 0;
        boolean hasGoodLength = (strength & goodLengh) != 0;
        boolean hasGreatLength = (strength & greatLength) != 0;

        if (!hasLetters && hasNumber && !hasSymbol)
            return "VERY WEAK";

        if (hasLetters && !hasNumber && !hasSymbol)
            return "WEAK";

        if (hasLetters && hasNumber && !hasSymbol)
            return "GOOD";

        if (hasBothCases && hasNumber && hasSymbol && hasGoodLength && !hasGreatLength)
            return "STRONG";

        if (hasBothCases && hasNumber && hasSymbol && hasGreatLength)
            return "VERY STRONG";

        return "GOOD";

        /*return switch (strength)
        {
            case 1 -> "VERY WEAK";
            case 2, 3 -> "WEAK";
            case 4 -> "GOOD";
            case 5 -> "VERY GOOD";
            case 6 -> "STRONG";
            default -> "UNKNOWN";
        };*/
    }

}

class Account {
    private String accountNumber;
    private String pin;
    private String fullName;
    private String age;
    private String fullAddress;
    private String phone;
    private float balance;
    private boolean deletion = false;

    public Account() {}

    public Account(String accountNumber, String pin, String fullName, String age, String fullAddress, String phone, float balance) {
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.fullName = fullName;
        this.age = age;
        this.fullAddress = fullAddress;
        this.phone = phone;
        this.balance = balance;
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }

    public String getPin() { return pin; }
    public void setPin(String pin) { this.pin = pin; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getAge() { return age; }
    public void setAge(String age) { this.age = age; }

    public String getFullAddress() { return fullAddress; }
    public void setFullAddress(String fullAddress) { this.fullAddress = fullAddress; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public float getBalance() { return balance; }
    public void setBalance(float balance) { this.balance = balance; }

    public boolean isDeletion() { return deletion; }
    public void setDeletion(boolean deletion) { this.deletion = deletion; }
}

class User {
    private String username;
    private String password;
    private int permissions;
    private boolean deletion = false;

    public User() {}

    public User(String username, String password, int permissions) {
        this.username = username;
        this.password = password;
        this.permissions = permissions;
    }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public int getPermissions() { return permissions; }
    public void setPermissions(int permissions) { this.permissions = permissions; }

    public boolean isDeletion() { return deletion; }
    public void setDeletion(boolean deletion) { this.deletion = deletion; }
}

void main()
{
    BankSystem system = new BankSystem();
    system.start();
}
