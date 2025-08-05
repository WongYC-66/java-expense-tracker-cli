### Built in JAVA
### part of learning project at https://roadmap.sh/projects/expense-tracker

# Prerequisite :
1. Install gradle , JAVA SDK

# Usage :

1. gradle build

1.  Feature:
    - Add Expense 
    - update Expense 
    - delete Expense
    - list all
    - summary
    - summary by month
    - load/write to CSV file
1.  Usage : 

    ```
        gradle run --args='expense-tracker add --description "Lunch" --amount 20'
        gradle run --args='expense-tracker add --description "Dinner" --amount 10'
        gradle run --args='expense-tracker list'
        gradle run --args='expense-tracker summary'
        gradle run --args='expense-tracker delete --id 2'
        gradle run --args='expense-tracker summary --month 8'
    ```

1. Date stored as data.csv

1. Example of CLI result:
![output](/output.png)

1. Example of CSV file:
![output2](/output2.png)
