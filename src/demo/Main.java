package demo;

import model.User;
import model.Group;
import dao.UserDAO;
import dao.GroupDAO;
import service.ExpenseService;
import service.SettlementService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        UserDAO userDAO = new UserDAO();
        GroupDAO groupDAO = new GroupDAO();
        ExpenseService expenseService = new ExpenseService();
        SettlementService settlementService = new SettlementService();

        int choice;

        do {
            System.out.println("\n===== Smart Expense Splitter =====");
            System.out.println("1. Add User");
            System.out.println("2. Create Group");
            System.out.println("3. Add Expense");
            System.out.println("4. View Balances");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch(choice) {

                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter email: ");
                    String email = sc.nextLine();
                    User user = new User(name,email);
                    userDAO.addUser(user);
                    break;

                case 2:
                    System.out.print("Enter group name: ");
                    String groupName = sc.nextLine();
                    Group group = new Group(groupName);
                    int groupId = groupDAO.createGroup(group);
                    System.out.println("Add members (comma separated user IDs): ");
                    String[] ids = sc.nextLine().trim().split("\\s*,\\s*");
                    System.out.println("Member IDs: " + Arrays.toString(ids));
                    for(String id : ids) {
                        groupDAO.addMember(groupId,Integer.parseInt(id));
                    }
                    break;

                case 3:
                    System.out.print("Enter Group ID: ");
                    int gId = sc.nextInt();
                    System.out.print("Enter Paid By User ID: ");
                    int paidBy = sc.nextInt();
                    System.out.print("Enter amount: ");
                    double amount = sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter description: ");
                    String desc = sc.nextLine();
                    System.out.print("Enter member IDs (comma separated) for splitting: ");
                    String[] memberIdsStr = sc.nextLine().trim().split("\\s*,\\s*");
                    List<Integer> memberIds = new ArrayList<>();
                    for(String mid : memberIdsStr) memberIds.add(Integer.parseInt(mid));
                    expenseService.addExpenseAndSplit(gId,paidBy,amount,desc,memberIds);
                    break;

                case 4:
                    settlementService.showBalances();
                    break;

                case 5:
                    System.out.println("👋 Thank you for using Smart Expense Splitter!");
                    break;

                default:
                    System.out.println("❌ Invalid choice, try again!");
            }

        } while(choice != 5);

        sc.close();
    }
}
