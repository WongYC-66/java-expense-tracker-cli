package org.example;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ExpenseManager {
    private int id = 0;
    private List<Expense> allExpense;

    public ExpenseManager() {
        File f = new File("data.csv");
        if (f.exists()) {
            System.err.println("File existed, loading ...");
            this.allExpense = loadData();
            this.id = this.allExpense.getLast().getId() + 1;
        } else {
            this.allExpense = new ArrayList<Expense>();
        }
    }

    public void listAll() {
        System.out.println("ID\tDate\t\tDescription\tAmount");
        ;
        this.allExpense.forEach(
                e -> {
                    String display = String.format("%s\t%s\t%s\t\t$%s",
                            e.getId(),
                            e.getDate(),
                            e.getDescription(),
                            e.getAmount());
                    System.out.println(display);
                });
    }

    public void add(String description, double amount) {
        if (isInvalidAmount(amount))
            return;
        this.allExpense.add(new Expense(id, description, (float) amount, null));
        id += 1;
    }

    public boolean update(int id, String newDesc, double newAmount) {
        if (newDesc == null)
            return false;

        if (isInvalidAmount(newAmount))
            return false;

        Expense itemToUpdate = findExpenseById(id);
        if (itemToUpdate == null)
            return false;

        itemToUpdate.setDescription(newDesc);
        itemToUpdate.setAmount((float) newAmount);
        return true;
    }

    public void delete(int id) {
        this.allExpense.removeIf(e -> e.getId() == id);
    }

    public void printSummary() {
        float totalAmount = this.allExpense
                .stream()
                .map(e -> e.getAmount())
                .reduce((float) 0.0, (e1, e2) -> e1 + e2);
        String displayString = String.format("Total expenses: $%s", totalAmount);
        System.out.println(displayString);
    }

    public void printSummary(int month) {
        float totalAmount = this.allExpense
                .stream()
                .filter(e -> e.getMonth() == month)
                .map(e -> e.getAmount())
                .reduce((float) 0.0, (e1, e2) -> e1 + e2);
        String monthName = Month.of(month).name(); // "JANUARY"
        String displayString = String.format("Total expenses for %s : $%s", monthName, totalAmount);
        System.out.println(displayString);
    }

    public void exportToCSV() {
        String data = buildExportStr();
        try {
            FileWriter myWriter = new FileWriter("data.csv");
            myWriter.write(data);
            myWriter.close();
            System.out.println("Successfully wrote to the file.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
        }
    }

    private String buildExportStr() {
        StringBuilder strBuilder = new StringBuilder();
        strBuilder.append("ID,Date,Description,Amount\n");
        this.allExpense.forEach(e -> {
            String expenseStr = String.format("%s,%s,%s,%s\n",
                    e.getId(),
                    e.getDate(),
                    e.getDescription(),
                    e.getAmount());
            strBuilder.append(expenseStr);
        });
        return strBuilder.toString();
    }

    private Expense findExpenseById(int id) {
        for (Expense item : this.allExpense) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    private boolean isInvalidAmount(double amount) {
        return amount < 0;
    }

    private List<Expense> loadData() {
        List<Expense> res = new ArrayList<>();
        try {
            File f = new File("data.csv");
            Scanner myReader = new Scanner(f);
            // skip header
            myReader.nextLine();

            while (myReader.hasNextLine()) {
                String[] data = myReader.nextLine().split(",");
                // add
                int id = Integer.valueOf(data[0]);
                LocalDate date = LocalDate.parse(data[1]);
                String desc = data[2];
                float amount = Float.parseFloat(data[3]);
                res.add(new Expense(id, desc, amount, date));
            }
            myReader.close();
            return res;
        } catch (FileNotFoundException e) {
            System.out.println("An error occurred.");
            e.printStackTrace();
            return res;
        }
    }
}
