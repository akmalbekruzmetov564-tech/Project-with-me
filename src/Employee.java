public class Employee {

    private static Employee employee;

    private Employee() {
    }

    public static Employee getInstance() {
        if (employee == null) {
            employee = new Employee();
        }
        return employee;
    }


    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
