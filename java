public class GreetingProgram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        System.out.println("Hello, My name is " + name + "!  And I am " + age + " years old. Welcome here to join to the new organization. Hope you are doing well....!");

    }
}
