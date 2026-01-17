package org.scalerproject.splitwise.models;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@Entity
public class Expense extends BaseModel{
    private String description;
    private int amount;
    private ExpenseType expenseType;
    private Group group;
    List<ExpenseUser> expenseUsers;
}
