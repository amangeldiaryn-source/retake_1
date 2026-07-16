package com.example;

import java.util.Objects;

public abstract class Member {
    protected String name;
    protected int id;
    protected String phone;
    protected String role;
    public abstract void displayInfo();

    public abstract String getName();
    public abstract int getId();
    public abstract String getPhone();
    public abstract String getRole();


    public abstract void setName(String name);
    public abstract void setPhone(String phone);

    public abstract void addMemberToDB();






    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return id == member.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public abstract String toString();
}