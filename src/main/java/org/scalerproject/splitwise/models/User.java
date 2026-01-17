package org.scalerproject.splitwise.models;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity( name = "users")
public class User extends BaseModel{
    private String description;
    private int amount;
    private ExpenseType expenseType;
}
