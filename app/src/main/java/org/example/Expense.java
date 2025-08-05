package org.example;

import java.time.LocalDate;

public class Expense {
    private int id;
    private LocalDate date;
    private String description;
    private float amount;

    public Expense(int id, String description, float amount, LocalDate date){
        this.id = id;
        this.description = description;
        this.amount = amount;
        this.date = LocalDate.now();
        if(date != null){
            this.date = date;
        }
    }

    public float getAmount() {
        return this.amount;
    }

    public LocalDate getDate() {
        return this.date;
    }

    public String getDescription() {
        return this.description;
    }

    public int getId() {
        return this.id;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getMonth(){
        return this.date.getMonthValue();
    }

}
