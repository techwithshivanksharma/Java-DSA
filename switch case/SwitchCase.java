import java.util.*;

class SwitchCase{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter your choice: ");  
        int choice = sc.nextInt(); 
        
        System.out.println(choice);

        switch (choice) {
            case 1:
                System.out.println("This is choice 1");
                break;
            case 2:
                System.out.println("This is choice 2");
                break;
            default:
                System.out.println("Invalid choice");
                break;
        }
    }
}