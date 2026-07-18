package com.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Staff extends Member {

    private double[][] schedule;


    public Staff(String name, int id, String phone, String role) {
        super(name, id, phone, role);
        this.schedule = new double[7][3];
        initializeSchedule();
    }

    public void displayInfo() {
        System.out.println(role + ": " + name + " (ID: " + id + ", тел: " + phone + ")");
    }

    @Override
    public String toString() {
        return "Member{" + "name='" + name + '\'' + ", id=" + id + ", role='" + role + '\'' + '}';
    }

    private void initializeSchedule() {

    for (int i = 0; i < 7; i++) {

        schedule[i][0] = i + 1;
        schedule[i][1] = -1.0;
        schedule[i][2] = -1.0;

    }


    String sql = "SELECT day_index, arrival_time, departure_time FROM shifts WHERE member_id = ?";


    try (Connection conn = DatabaseConnection.getConnection();
         PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
        pstmt.setInt(1, this.id);
        

        try (ResultSet rs = pstmt.executeQuery()) {

            boolean hasShifts = false;


            while (rs.next()) {

                hasShifts = true;

                int dayIndex = rs.getInt("day_index");
                double arrival = rs.getDouble("arrival_time");
                double departure = rs.getDouble("departure_time");


                if (dayIndex >= 0 && dayIndex < 7) {

                    schedule[dayIndex][1] = arrival;
                    schedule[dayIndex][2] = departure;

                }

            }


            if (hasShifts) {

                System.out.println("DB: Расписание для пользователя '" + name + "' (ID: " + id + ") успешно загружено из базы!");

            } else {

                    System.out.println("DB: У пользователя '" + name + "' (ID: " + id + ") пока нет сохраненных смен. Использованы дефолтные.");

            }

            }


        } catch (SQLException e) {

            System.err.println("DB: Ошибка при загрузке расписания для пользователя ID: " + id);
            e.printStackTrace();

        }

    }
    public void setShift(int dayIndex, double arrivalTime, double departureTime) {
        if (dayIndex >= 0 && dayIndex < 7) {
            schedule[dayIndex][1] = arrivalTime;
            schedule[dayIndex][2] = departureTime;
            updateShiftInDB(dayIndex, arrivalTime, departureTime);

        }
    }

    public void removeShift(int dayIndex) {
        if (dayIndex >= 0 && dayIndex < 7) {
            schedule[dayIndex][1] = -1.0;
            schedule[dayIndex][2] = -1.0;
            deleteShiftFromDB(dayIndex);
        }
    }


    public void updateShiftInDB(int dayIndex, double arrivalTime, double departureTime) {
        // 1. Сначала обновляем локальный массив в Java
        setShift(dayIndex, arrivalTime, departureTime);

        // 2. SQL запрос: если смена на этот день уже есть — перезапишем время, если нет — вставим новую
        String sql = "INSERT INTO shifts (member_id, day_index, arrival_time, departure_time) " +
                 "VALUES (?, ?, ?, ?) " +
                 "ON DUPLICATE KEY UPDATE arrival_time = VALUES(arrival_time), departure_time = VALUES(departure_time)";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setInt(1, this.id);
            pstmt.setInt(2, dayIndex);
            pstmt.setDouble(3, arrivalTime);
            pstmt.setDouble(4, departureTime);

            pstmt.executeUpdate();
            System.out.println("DB: Смена на день " + dayIndex + " для '" + name + "' успешно обновлена в базе данных!");

        } catch (SQLException e) {
            System.err.println("DB: Не удалось обновить смену в БД.");
            e.printStackTrace();
        }
    }
    public void deleteShiftFromDB(int dayIndex) {
        // 1. Сначала очищаем локальный массив в Java (ставим -1.0)
        removeShift(dayIndex);

        // 2. SQL запрос на удаление конкретной смены конкретного пользователя
        String sql = "DELETE FROM shifts WHERE member_id = ? AND day_index = ?";

        try (Connection conn = DatabaseConnection.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)) {
        
            pstmt.setInt(1, this.id);
            pstmt.setInt(2, dayIndex);

            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("DB: Смена на день " + dayIndex + " для '" + name + "' успешно удалена из базы!");
            } else {
                System.out.println("DB: Смены на день " + dayIndex + " и так не было в базе данных.");
            }
    

        } catch (SQLException e) {
            System.err.println("DB: Не удалось удалить смену из БД.");
            e.printStackTrace();
        }
    }

    public double[][] getSchedule() {
        return schedule;
    }

    public void displaySchedule() {
        String[] days = {"Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье"};
        for (int i = 0; i < 7; i++) {
            System.out.print(days[i] + ": ");
            if (schedule[i][1] == -1.0) {
                System.out.println("Выходной");
            } else {
                System.out.printf("Смена с %.1f до %.1f%n", schedule[i][1], schedule[i][2]);
            }
        }
    }

    public void addMemberToDB() {
        String sql = "INSERT INTO members (name, id, phone, role) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setInt(2, id);
            pstmt.setString(3, phone);
            pstmt.setString(4, role);
            
            pstmt.executeUpdate();
            System.out.println("DB объявляет: Пользователь '" + name + "' успешно сохранен в базу данных!");
            
        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить пользователя в БД.");
            e.printStackTrace();
        }
    }

    // Добавление смены для сотрудника в базу данных
    private static final String INSERT_SHIFT_SQL = 
        "INSERT INTO shifts (member_id, day_index, arrival_time, departure_time) " +
        "VALUES (?, ?, ?, ?) " +
        "ON DUPLICATE KEY UPDATE arrival_time = ?, departure_time = ?";

    public void addShiftToDatabase(int dayIndex, double arrivalTime, double departureTime) {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(INSERT_SHIFT_SQL)) {
            
            pstmt.setInt(1, id);
            pstmt.setInt(2, dayIndex);
            pstmt.setDouble(3, arrivalTime);
            pstmt.setDouble(4, departureTime);
            pstmt.setDouble(5, arrivalTime);
            pstmt.setDouble(6, departureTime);
            
            pstmt.executeUpdate();
            System.out.println("DB объявляет: Смена для пользователя '" + name + "' успешно сохранена в базу данных!");
            
        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить смену в БД.");
            e.printStackTrace();
        }
    }
    // Метод для сохранения полного расписания сотрудника в базу данных
    public void saveFullScheduleToDatabase() {
        String deleteSql = "DELETE FROM shifts WHERE member_id = ?";

        try (Connection conn = DatabaseConnection.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement delStmt = conn.prepareStatement(deleteSql)) {
                delStmt.setInt(1, id);
                delStmt.executeUpdate();
            }

            // Теперь вставляем только актуальные рабочие смены
            try (PreparedStatement pstmt = conn.prepareStatement(INSERT_SHIFT_SQL)) {
                for (int i = 0; i < 7; i++) {
                    double arrival = schedule[i][1];
                    double departure = schedule[i][2];

                    if (arrival != -1.0) {
                        pstmt.setInt(1, id);
                        pstmt.setInt(2, i);
                        pstmt.setDouble(3, arrival);
                        pstmt.setDouble(4, departure);
                        pstmt.setDouble(5, arrival);
                        pstmt.setDouble(6, departure);
                        pstmt.addBatch();
                    }
                }
                pstmt.executeBatch();
            }

            conn.commit();
            System.out.println("DB объявляет: Полное расписание для '" + name + "' успешно обновлено в БД!");

        } catch (SQLException e) {
            System.err.println("DB объявляет: Не удалось сохранить полное расписание.");
            e.printStackTrace();
        }
    }

    // Получение информации о сотруднике из базы данных по ID
    public static Staff getStaffFromDB(int staffId) {
        String baseSql = "SELECT name, phone, role FROM members WHERE id = ?";
        String uniqueSql = "SELECT day_index, arrival_time, departure_time FROM shifts WHERE member_id = ?";
        Staff staff = null;

        try (Connection conn = DatabaseConnection.getConnection()) {
            try (PreparedStatement pstmt = conn.prepareStatement(baseSql)) {
                pstmt.setInt(1, staffId);
                try (ResultSet rs = pstmt.executeQuery()) {
                    if (rs.next()) {
                        String name = rs.getString("name");
                        String phone = rs.getString("phone");
                        String role = rs.getString("role");
                        staff = new Staff(name, staffId, phone, role);
                    }
                }
            }

            if (staff != null) {
                try (PreparedStatement pstmt = conn.prepareStatement(uniqueSql)) {
                    pstmt.setInt(1, staffId);
                    try (ResultSet rs = pstmt.executeQuery()) {
                        while (rs.next()) {
                            int dayIndex = rs.getInt("day_index");
                            double arrival = rs.getDouble("arrival_time");
                            double departure = rs.getDouble("departure_time");
                            staff.setShift(dayIndex, arrival, departure);
                        }
                    }
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return staff;
    }
}