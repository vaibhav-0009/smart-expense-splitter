package service;

import dao.ExpenseDAO;
import dao.TransactionDAO;
import model.Expense;
import model.Transaction;
import java.util.List;

public class ExpenseService {

    private ExpenseDAO expenseDAO = new ExpenseDAO();
    private TransactionDAO transactionDAO = new TransactionDAO();

    public void addExpenseAndSplit(int groupId,int paidBy,double amount,String description,List<Integer> memberIds) {

        Expense expense = new Expense(groupId,paidBy,amount,description);
        int expenseId = expenseDAO.addExpense(expense);
        System.out.println("Generated expenseId: " + expenseId);

        double splitAmount = amount / memberIds.size();

        for(int userId : memberIds) {
            if(userId != paidBy) {
                Transaction t = new Transaction(userId,paidBy,splitAmount,expenseId);
                transactionDAO.addTransaction(t);
            }
        }
        System.out.println("✅ Expense added & split successfully");
    }
}
