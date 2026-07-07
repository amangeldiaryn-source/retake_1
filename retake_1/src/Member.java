public class Member {
    private String name;
    private int id;
    private String phone;


    public Member(String name, int id, String phone) {
        this.name = name;
        this.id = id;
        this.phone = phone;
    }

    public String getName() { return name; }
    public int getId() { return id; }
    public String getPhone() { return phone; }

    public void setName(String name) { this.name = name; }
    public void setPhone(String phone) { this.phone = phone; }

    public void displayInfo() {
        System.out.println("Читатель: " + name + " (ID: " + id + ", тел: " + phone + ")");
    }


}
