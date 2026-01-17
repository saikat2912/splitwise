package org.scalerproject.splitwise.models;

import java.util.List;

public class Group extends BaseModel{
    private String name;
    private User admin;
    private List<User> members;
    private List<Expense> expenses;
}
