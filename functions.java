package Activity_Functions;

public class functions {
    String name;
    int age;
    String address;
    int grade;

    public functions () {

}
public functions(String name, int age, String address,int grade) {
    this.name = name;
    this.age = age;
    this.address = address;
    this.grade = grade;
}

    public void fullname (String name) {
        System.out.println("Your full name is: " + name + "\n");
    }

    public void nameAge (String name, int age) {
        System.out.println("Your Fullname: " + name + "\n" + "Your Age: " + age + "\n");
    }

    public void nameAddress (String name, String address) {
        System.out.println("Your Fullname: " + name + "\n" + "Your Address: " + address + "\n");
    }

    public void nameGrade (String name, int grade) {
        System.out.println("Your Fullname: " + name + "\n" + "Your Grade: " + grade + "\n");
    }

    public void allValues (String name, int age, String address, int grade) {
        System.out.println("All Details: " + "\n" + "Your Fullname: " + name + "\n" + "Your Age: " + age + "\n" + "Your Address: " + address + "\n" + "Your Grade: " + grade);

    }
}