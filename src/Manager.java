class Manager extends Employee {

    Manager(double salary) {
        super(salary);
    }

    void increaseSalary(double amount) {
        if (amount > 0) {
            salary += amount;
            System.out.println("Зарплата " + amount + " сомго көбөйдү.");
        }
    }
    void getSalary() {
        System.out.println("Учурдагы зарплата: " + salary);
    }
}