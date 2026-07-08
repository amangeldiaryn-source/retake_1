import java.util.Objects;

public class Member {
    protected String name;
    protected int id;
    protected String phone;
    protected String role;

    public Member(String name, int id, String phone) {
        this.name = name;
        this.id = id;
        this.phone = phone;
        this.role = "Пользователь";
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    public void displayInfo() {
        System.out.println(role + ": " + name + " (ID: " + id + ", тел: " + phone + ")");
    }


    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Member member = (Member) o;
        return id == member.id;
    }


    public int hashCode() {
        return Objects.hash(id);
    }


    public String toString() {
        return "Member{" + "name='" + name + '\'' + ", id=" + id + ", role='" + role + '\'' + '}';
    }
}