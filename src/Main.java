//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        Manager manager = new Manager(50000);

        manager.getSalary();
        manager.increaseSalary(10000);
        manager.getSalary();
    }
}