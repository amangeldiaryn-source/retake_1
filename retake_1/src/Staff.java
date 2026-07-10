import java.util.ArrayList;
import java.util.Objects;

public class Staff extends Member {

    private double[][] schedule;

    public Staff(String name, int id, String phone, String role) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.role = "Пользователь";
        this.role = role;
        this.schedule = new double[7][3];
        initializeSchedule();
    }
    public void displayInfo() {
        System.out.println(role + ": " + name + " (ID: " + id + ", тел: " + phone + ")");
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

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
    }

    public void setShift(int dayIndex, double arrivalTime, double departureTime) {
        if (dayIndex >= 0 && dayIndex < 7) {
            schedule[dayIndex][1] = arrivalTime;
            schedule[dayIndex][2] = departureTime;
        }
    }

    public void removeShift(int dayIndex) {
        if (dayIndex >= 0 && dayIndex < 7) {
            schedule[dayIndex][1] = -1.0;
            schedule[dayIndex][2] = -1.0;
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
                System.out.printf("Смена с "+schedule[i][1]+" до "+schedule[i][2]);
            }
        }
    }







}