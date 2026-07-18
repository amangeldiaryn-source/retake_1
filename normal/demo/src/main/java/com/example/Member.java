package com.example;

import java.util.Objects;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public abstract class Member {
    
    protected String name;
    protected int id;
    protected String phone;
    protected String role;

    public Member(){
    }

    public Member(String name, int id, String phone, String role) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.role = role;
    }

    public abstract void displayInfo();
    public abstract void addMemberToDB();

    public String getName() { return name; }
    public int getId() { return id; }
    public String getPhone() { return phone; }
    public String getRole() { return role; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setRole(String role) { this.role = role; }

    public static ArrayList<Member> getMembers() {
        ArrayList<Member> members = new ArrayList<>();
        String query = "SELECT id, name, phone, role FROM members";
        ArrayList<RawMemberData> rawDataList = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet resultSet = stmt.executeQuery()) {

            while (resultSet.next()) {
                rawDataList.add(new RawMemberData(
                    resultSet.getInt("id"),
                    resultSet.getString("name"),
                    resultSet.getString("phone"),
                    resultSet.getString("role")
                ));
            }

        } catch (SQLException e) {
            System.err.println("DB объявляет: Ошибка при получении всех пользователей из базы данных.");
            e.printStackTrace();
            return members;
        }

        for (RawMemberData data : rawDataList) {
            Member member;
            if ("Reader".equals(data.role)) {
                member = new Reader(data.name, data.id, data.phone);
            } else {
                member = new Staff(data.name, data.id, data.phone, data.role);
            }
            members.add(member);
        }

        return members;
    }

    private static class RawMemberData {
        int id;
        String name;
        String phone;
        String role;

        RawMemberData(int id, String name, String phone, String role) {
            this.id = id;
            this.name = name;
            this.phone = phone;
            this.role = role;
        }
    }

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
    public String toString() {
        return "Member{id=" + id + ", name='" + name + '\'' + ", role='" + role + '\'' + '}';
    }
}